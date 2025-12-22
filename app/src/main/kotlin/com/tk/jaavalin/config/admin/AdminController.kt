package com.tk.jaavalin.config.admin



import com.tk.jaavalin.config.ConfigService
import com.tk.jaavalin.config.models.Property
import io.javalin.Javalin

fun setupAdminRoutes(app: Javalin, service: ConfigService) {
    app.get("/admin") { ctx ->
        ctx.html(adminPage())
    }

    app.get("/admin/properties") { ctx ->
        val app = ctx.queryParam("app")
        val profile = ctx.queryParam("profile")

        if (app.isNullOrBlank() || profile.isNullOrBlank()) {
            ctx.html(propertiesListHtml(emptyList<Property>()))
            return@get
        }

        val props = service.getProperties(app, profile)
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
        
        // Return the updated value view
        ctx.html(cancelEditPropertyValueHtml(prop.applicationName, prop.profile, prop.propertyKey, prop.propertyValue))
    }

    app.delete("/admin/properties") { ctx ->
        val app = ctx.queryParam("app")!!
        val profile = ctx.queryParam("profile")!!
        val key = ctx.queryParam("key")!!
        
        service.deleteProperty(app, profile, key)
        
        // Return empty response with 204 No Content - htmx will remove the row
        val props = service.getProperties(app, profile)
        ctx.html(propertiesListHtml(props))
    }

    app.get("/admin/properties/edit") { ctx ->
        val app = ctx.queryParam("app")!!
        val profile = ctx.queryParam("profile")!!
        val key = ctx.queryParam("key")!!
        val value = ctx.queryParam("value")!!

        ctx.html(editPropertyValueHtml(app, profile, key, value))
    }

    app.get("/admin/properties/cancel") { ctx ->
        val app = ctx.queryParam("app")!!
        val profile = ctx.queryParam("profile")!!
        val key = ctx.queryParam("key")!!
        val value = ctx.queryParam("value")!!

        ctx.html(cancelEditPropertyValueHtml(app, profile, key, value))
    }
}
