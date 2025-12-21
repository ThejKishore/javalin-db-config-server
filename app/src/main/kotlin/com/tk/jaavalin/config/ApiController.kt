package com.tk.jaavalin.config


import io.javalin.Javalin

fun setupApiRoutes(app: Javalin, service: ConfigService) {
    app.get("/config/{app}/{profile}/{label}") { ctx ->
        val app = ctx.pathParam("app")
        val profile = ctx.pathParam("profile")
        val label = ctx.pathParam("label")
        ctx.contentType("application/x-yaml")
        ctx.result(service.getPropertiesAsYaml(app, profile, label))
    }

    app.get("/config/{app}/{profile}") { ctx ->
        val app = ctx.pathParam("app")
        val profile = ctx.pathParam("profile")
        ctx.contentType("application/x-yaml")
        ctx.result(service.getPropertiesAsYamlByAppAndProfile(app, profile))
    }
}