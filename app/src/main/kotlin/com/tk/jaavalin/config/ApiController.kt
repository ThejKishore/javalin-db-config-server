package com.tk.jaavalin.config


import io.javalin.Javalin

fun setupApiRoutes(app: Javalin, service: ConfigService) {

    app.get("/config/{app}/{profile}") { ctx ->
        val app = ctx.pathParam("app")
        val profile = ctx.pathParam("profile")
        ctx.contentType("application/x-yaml")
        ctx.result(service.getPropertiesAsYamlByAppAndProfile(app, profile))
    }
}