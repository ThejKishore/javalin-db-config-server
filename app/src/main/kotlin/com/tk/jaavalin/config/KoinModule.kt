package com.tk.jaavalin.config

import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import io.javalin.micrometer.MicrometerPlugin
import io.micrometer.core.instrument.binder.jvm.ClassLoaderMetrics
import io.micrometer.core.instrument.binder.jvm.JvmGcMetrics
import io.micrometer.core.instrument.binder.jvm.JvmMemoryMetrics
import io.micrometer.core.instrument.binder.jvm.JvmThreadMetrics
import io.micrometer.core.instrument.binder.system.DiskSpaceMetrics
import io.micrometer.core.instrument.binder.system.ProcessorMetrics
import io.micrometer.core.instrument.binder.system.UptimeMetrics
import io.micrometer.prometheusmetrics.PrometheusConfig
import io.micrometer.prometheusmetrics.PrometheusMeterRegistry
import org.jdbi.v3.core.Jdbi
import org.jdbi.v3.core.kotlin.KotlinPlugin
import org.koin.dsl.module
import java.io.File
import javax.sql.DataSource

val appModule = module {
    single<DataSource> {
        val config = HikariConfig().apply {
            jdbcUrl = "jdbc:h2:./data/configdb;AUTO_SERVER=TRUE"
            username = "sa"
            password = ""
            maximumPoolSize = 10
        }
        HikariDataSource(config)
    }
    single {
        Jdbi.create(get<DataSource>())
            .installPlugin(KotlinPlugin())
    }
    single { ConfigService(get()) }

    single { KubeRoutes(get(),get())}

    //Registering the promethus and setting it in MicrometerPlugin
    single { PrometheusMeterRegistry(PrometheusConfig.DEFAULT) }
    single {
        MicrometerPlugin {
            val registry = get<PrometheusMeterRegistry>()
            // add a tag to all reported values to simplify filtering in large installations:
            registry.config().commonTags("application", "Javalin-Config-Server");
            ClassLoaderMetrics().bindTo(registry);
            JvmMemoryMetrics().bindTo(registry);
            JvmGcMetrics().bindTo(registry);
            JvmThreadMetrics().bindTo(registry);
            UptimeMetrics().bindTo(registry);
            ProcessorMetrics().bindTo(registry);
            DiskSpaceMetrics(File("/")).bindTo(registry);

            MicrometerPlugin(){
                    micrometerPluginConfig -> micrometerPluginConfig.registry = registry
            }
        }
    }
}