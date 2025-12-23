package com.tk.jaavalin

import com.tk.jaavalin.config.ConfigService
import com.tk.jaavalin.config.KubeRoutes
import com.tk.jaavalin.config.adminView.setupAdminRoutes
import com.tk.jaavalin.config.appModule
import com.tk.jaavalin.config.error.ApiException
import com.tk.jaavalin.config.error.ErrorResponse
import com.tk.jaavalin.config.error.ErrorTranslator
import com.tk.jaavalin.config.setupApiRoutes
import io.javalin.Javalin
import io.javalin.http.HttpStatus
import io.javalin.micrometer.MicrometerPlugin
import io.javalin.openapi.OpenApiInfo
import io.javalin.openapi.plugin.OpenApiPlugin
import io.javalin.openapi.plugin.redoc.ReDocPlugin
import io.javalin.openapi.plugin.swagger.SwaggerPlugin
import org.koin.core.context.GlobalContext
import org.koin.core.context.startKoin


object Application

val log = org.slf4j.LoggerFactory.getLogger(Application::class.java)!!

fun main() {

    startKoin { modules(appModule) }

    val service = GlobalContext.get().get<ConfigService>()
    val micrometerPlugin = GlobalContext.get().get<MicrometerPlugin>()
    val kubeRoutes = GlobalContext.get().get<KubeRoutes>()

    //
    val app = Javalin.create { config ->
        config.http.defaultContentType = "text/html"
        config.contextResolver.ip = { ctx -> ctx.header("X-Forwarded-For") ?: ctx.req().remoteAddr }
        config.router.treatMultipleSlashesAsSingleSlash = true
        config.router.ignoreTrailingSlashes = true
        config.router.contextPath = "/plt/configserver"
        config.requestLogger.http { ctx, ms ->
            log.info("Request from Ip :${ctx.req().remoteAddr} , Method: ${ctx.method()} Url Path :${ctx.path()} took $ms ms")
        }
        config.useVirtualThreads = true
        config.showJavalinBanner = false

        config.registerPlugin(OpenApiPlugin { pluginConfig ->
            pluginConfig.withDefinitionConfiguration { version, definition ->
                definition.withInfo { info: OpenApiInfo ->
                    info.title = "Javalin OpenAPI example "
                }
                definition.withServer { server ->
                    server.url = "http://localhost:7070/plt/configserver"
                    server.description = "Local Server"
                }
            }
        })
        config.registerPlugin(SwaggerPlugin())
        config.registerPlugin(ReDocPlugin())
        config.registerPlugin(micrometerPlugin)
    }.apply {
        exception(ApiException::class.java) { e, ctx ->
            val correlation = java.util.UUID.randomUUID().toString()
            val body = ErrorResponse(
                status = e.status.code,
                error = e.status.message,
                message = e.message,
                details = e.details,
                correlationId = correlation
            )
            ctx.status(e.status).json(body)
        }
        exception(org.valiktor.ConstraintViolationException::class.java) { e, ctx ->
            val api = ErrorTranslator.fromThrowable(e) as ApiException
            val correlation = java.util.UUID.randomUUID().toString()
            val body = ErrorResponse(
                status = api.status.code,
                error = api.status.message,
                message = api.message,
                details = api.details,
                correlationId = correlation
            )
            ctx.status(api.status).json(body)
        }
        exception(Exception::class.java) { e, ctx ->
            val api = ErrorTranslator.fromThrowable(e)
            val correlation = java.util.UUID.randomUUID().toString()
            val body = ErrorResponse(
                status = api.status.code,
                error = api.status.message,
                message = api.message,
                details = api.details,
                correlationId = correlation
            )
            ctx.status(api.status).json(body)
        }
        error(HttpStatus.NOT_FOUND) { ctx -> ctx.json(mapOf("status" to 404, "error" to "Not Found")) }
    }.start(7070)

    setupApiRoutes(app, service)
    setupAdminRoutes(app, service)
    app.get("/prometheus",kubeRoutes::prometheusScrape)
    app.get("/health",kubeRoutes::health)
    app.get("/liveness",kubeRoutes::liveness)
    app.get("/readiness",kubeRoutes::readiness)


    log.info("Config Server started on http://localhost:7070/plt/configserver")
    log.info("Admin UI: http://localhost:7070/plt/configserver/admin")
    log.info("API endpoint: http://localhost:7070/plt/configserver/config/{app}/{profile}/{label}")

    //Displaying the server started message displaying the unprotected server url for quick check
    log.info("Check out Openapi.json at http://localhost:7070/plt/configserver/openapi")
    log.info("Check out ReDoc docs at http://localhost:7070/plt/configserver/redoc")
    log.info("Check out Swagger UI docs at http://localhost:7070/plt/configserver/swagger")
    log.info("Check out Prometheus scrap endpoint http://localhost:7070/plt/configserver/prometheus")
    log.info("Check out Prometheus scrap endpoint http://localhost:7070/plt/configserver/health")
    log.info("Check out Prometheus scrap endpoint http://localhost:7070/plt/configserver/liveness")
    log.info("Check out Prometheus scrap endpoint http://localhost:7070/plt/configserver/readiness")
}