package com.tk.jaavalin.config.models

data class Property(
    val applicationName: String,
    val profile: String,
    val label: String,
    val propertyKey: String,
    val propertyValue: String
)