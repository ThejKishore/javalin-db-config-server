package com.tk.jaavalin.config.adminView




import com.tk.jaavalin.config.ConfigService
import com.tk.jaavalin.config.models.Property
import io.javalin.Javalin


fun setupAdminRoutes(app: Javalin, service: ConfigService) {
    // Main index page
    app.get("/admin") { ctx ->
        ctx.html(indexPage())
    }

    app.get("/admin/feature-flags-admin") { ctx ->
        ctx.html(featureFlagsAdminPage())
    }

    app.get("/admin/config-server-admin") { ctx ->
        ctx.html(configServerAdminPage())
    }

    app.get("/admin/dynamic-route-admin") { ctx ->
        ctx.html(dynamicRouteAdminPage())
    }

    app.get("/admin/contact") { ctx ->
        ctx.html(contactPage())
    }

    // Config Server Admin API routes
    app.get("/admin/properties") { ctx ->
        val appName = ctx.queryParam("app")
        val profile = ctx.queryParam("profile")

        if (appName.isNullOrBlank() || profile.isNullOrBlank()) {
            ctx.html(propertiesListHtml(emptyList()))
            return@get
        }

        val props = service.getProperties(appName, profile)
        ctx.html(propertiesListHtml(props))
    }

    app.post("/admin/properties") { ctx ->
        val prop = Property(
            applicationName = ctx.formParam("applicationName")!!,
            profile = ctx.formParam("profile")!!,
            propertyKey = ctx.formParam("propertyKey")!!,
            propertyValue = ctx.formParam("propertyValue")!!
        )
        service.insertProperty(prop)

        val props = service.getProperties(prop.applicationName, prop.profile)
        ctx.html(propertiesListHtml(props))
    }

    app.put("/admin/properties") { ctx ->
        val prop = Property(
            applicationName = ctx.formParam("applicationName")!!,
            profile = ctx.formParam("profile")!!,
            propertyKey = ctx.formParam("propertyKey")!!,
            propertyValue = ctx.formParam("propertyValue")!!
        )
        service.updateProperty(prop)

        ctx.html(cancelEditPropertyValueHtml(prop.applicationName, prop.profile, prop.propertyKey, prop.propertyValue))
    }

    app.delete("/admin/properties") { ctx ->
        val appName = ctx.queryParam("app")!!
        val profile = ctx.queryParam("profile")!!
        val key = ctx.queryParam("key")!!

        service.deleteProperty(appName, profile, key)

        val props = service.getProperties(appName, profile)
        ctx.html(propertiesListHtml(props))
    }

    app.get("/admin/properties/edit") { ctx ->
        val appName = ctx.queryParam("app")!!
        val profile = ctx.queryParam("profile")!!
        val key = ctx.queryParam("key")!!
        val value = ctx.queryParam("value")!!

        ctx.html(editPropertyValueHtml(appName, profile, key, value))
    }

    app.get("/admin/properties/cancel") { ctx ->
        val appName = ctx.queryParam("app")!!
        val profile = ctx.queryParam("profile")!!
        val key = ctx.queryParam("key")!!
        val value = ctx.queryParam("value")!!

        ctx.html(cancelEditPropertyValueHtml(appName, profile, key, value))
    }
}





