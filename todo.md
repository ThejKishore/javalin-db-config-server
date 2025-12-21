# Config Server - Complete Project Structure

## Project Directory Structure:
```
config-server/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
├── gradle/
│   └── wrapper/
│       ├── gradle-wrapper.jar
│       └── gradle-wrapper.properties
└── src/
    └── main/
        ├── kotlin/
        │   └── com/
        │       └── config/
        │           ├── Application.kt
        │           ├── models/
        │           │   └── Property.kt
        │           ├── dao/
        │           │   └── PropertyDao.kt
        │           ├── service/
        │           │   └── ConfigService.kt
        │           ├── controller/
        │           │   ├── ApiController.kt
        │           │   └── AdminController.kt
        │           ├── views/
        │           │   └── HtmlViews.kt
        │           └── config/
        │               └── KoinModule.kt
        └── resources/
            └── application.yaml
```

---

## File: build.gradle.kts
```kotlin
plugins {
    kotlin("jvm") version "1.9.22"
    application
}

group = "com.config"
version = "1.0.0"

repositories {
    mavenCentral()
}

dependencies {
    // Javalin
    implementation("io.javalin:javalin:6.7.0")
    
    // JDBI
    implementation("org.jdbi:jdbi3-core:3.45.1")
    implementation("org.jdbi:jdbi3-kotlin:3.45.1")
    implementation("org.jdbi:jdbi3-kotlin-sqlobject:3.45.1")
    
    // Koin
    implementation("io.insert-koin:koin-core:3.5.3")
    
    // H2 Database
    implementation("com.h2database:h2:2.2.224")
    
    // Hoplite
    implementation("com.sksamuel.hoplite:hoplite-core:2.7.5")
    implementation("com.sksamuel.hoplite:hoplite-yaml:2.7.5")
    
    // HikariCP
    implementation("com.zaxxer:HikariCP:5.1.0")
    
    // OpenAPI
    implementation("io.javalin.community.openapi:javalin-openapi-plugin:6.7.0")
    implementation("io.javalin.community.openapi:javalin-swagger-plugin:6.7.0")
    
    // HTML DSL
    implementation("org.jetbrains.kotlinx:kotlinx-html-jvm:0.11.0")
    
    // Logging
    implementation("org.slf4j:slf4j-simple:2.0.9")
    
    // YAML
    implementation("org.yaml:snakeyaml:2.2")
}

application {
    mainClass.set("com.config.ApplicationKt")
}

kotlin {
    jvmToolchain(17)
}
```

---

## File: settings.gradle.kts
```kotlin
rootProject.name = "config-server"
```

---

## File: gradle.properties
```properties
kotlin.code.style=official
org.gradle.jvmargs=-Xmx2048m
```

---

## File: src/main/resources/application.yaml
```yaml
database:
  url: "jdbc:h2:./data/configdb;AUTO_SERVER=TRUE"
  username: "sa"
  password: ""
  
server:
  port: 7070
```

---

## File: src/main/kotlin/com/config/Application.kt
```kotlin
package com.config

import io.javalin.Javalin
import org.koin.core.context.startKoin

fun main() {
    startKoin { modules(appModule) }
    
    val service = org.koin.core.component.KoinComponent::class.java
        .getDeclaredConstructor().newInstance()
        .let { (it as org.koin.core.component.KoinComponent).getKoin().get<ConfigService>() }

    val app = Javalin.create { config ->
        config.http.defaultContentType = "text/html"
    }.start(7070)

    setupApiRoutes(app, service)
    setupAdminRoutes(app, service)

    println("Config Server started on http://localhost:7070")
    println("Admin UI: http://localhost:7070/admin")
    println("API endpoint: http://localhost:7070/config/{app}/{profile}/{label}")
}
```

---

## File: src/main/kotlin/com/config/models/Property.kt
```kotlin
package com.config

data class Property(
    val applicationName: String,
    val profile: String,
    val label: String,
    val propertyKey: String,
    val propertyValue: String
)
```

---

## File: src/main/kotlin/com/config/dao/PropertyDao.kt
```kotlin
package com.config

import org.jdbi.v3.sqlobject.statement.SqlQuery
import org.jdbi.v3.sqlobject.statement.SqlUpdate

interface PropertyDao {
    @SqlUpdate("""
        CREATE TABLE IF NOT EXISTS properties (
            application_name VARCHAR(255) NOT NULL,
            profile VARCHAR(255) NOT NULL,
            label VARCHAR(255) NOT NULL,
            property_key VARCHAR(255) NOT NULL,
            property_value TEXT NOT NULL,
            PRIMARY KEY (application_name, profile, label, property_key)
        )
    """)
    fun createTable()

    @SqlQuery("""
        SELECT application_name, profile, label, property_key, property_value 
        FROM properties 
        WHERE application_name = :app AND profile = :profile AND label = :label
    """)
    fun getProperties(app: String, profile: String, label: String): List<Property>

    @SqlQuery("""
        SELECT application_name, profile, label, property_key, property_value 
        FROM properties 
        WHERE application_name = :app AND profile = :profile
    """)
    fun getPropertiesByAppAndProfile(app: String, profile: String): List<Property>

    @SqlQuery("SELECT DISTINCT application_name FROM properties ORDER BY application_name")
    fun getAllApplications(): List<String>

    @SqlQuery("SELECT DISTINCT profile FROM properties WHERE application_name = :app ORDER BY profile")
    fun getProfiles(app: String): List<String>

    @SqlQuery("SELECT DISTINCT label FROM properties WHERE application_name = :app AND profile = :profile ORDER BY label")
    fun getLabels(app: String, profile: String): List<String>

    @SqlUpdate("""
        INSERT INTO properties (application_name, profile, label, property_key, property_value)
        VALUES (:applicationName, :profile, :label, :propertyKey, :propertyValue)
        ON CONFLICT (application_name, profile, label, property_key) 
        DO UPDATE SET property_value = :propertyValue
    """)
    fun upsertProperty(
        applicationName: String,
        profile: String,
        label: String,
        propertyKey: String,
        propertyValue: String
    )

    @SqlUpdate("""
        DELETE FROM properties 
        WHERE application_name = :app AND profile = :profile AND label = :label AND property_key = :key
    """)
    fun deleteProperty(app: String, profile: String, label: String, key: String)
}
```

---

## File: src/main/kotlin/com/config/service/ConfigService.kt
```kotlin
package com.config

import org.jdbi.v3.core.Jdbi
import org.yaml.snakeyaml.Yaml

class ConfigService(private val jdbi: Jdbi) {
    init {
        jdbi.useExtension<PropertyDao, Unit>(PropertyDao::class.java) { it.createTable() }
    }

    fun getPropertiesAsYaml(app: String, profile: String, label: String): String {
        val props = jdbi.withExtension<PropertyDao, List<Property>>(PropertyDao::class.java) {
            it.getProperties(app, profile, label)
        }
        return convertToYaml(props)
    }

    fun getPropertiesAsYamlByAppAndProfile(app: String, profile: String): String {
        val props = jdbi.withExtension<PropertyDao, List<Property>>(PropertyDao::class.java) {
            it.getPropertiesByAppAndProfile(app, profile)
        }
        return convertToYaml(props)
    }

    fun getProperties(app: String, profile: String, label: String): List<Property> {
        return jdbi.withExtension<PropertyDao, List<Property>>(PropertyDao::class.java) {
            it.getProperties(app, profile, label)
        }
    }

    fun getPropertiesByAppAndProfile(app: String, profile: String): List<Property> {
        return jdbi.withExtension<PropertyDao, List<Property>>(PropertyDao::class.java) {
            it.getPropertiesByAppAndProfile(app, profile)
        }
    }

    fun getAllApplications(): List<String> {
        return jdbi.withExtension<PropertyDao, List<String>>(PropertyDao::class.java) {
            it.getAllApplications()
        }
    }

    fun getProfiles(app: String): List<String> {
        return jdbi.withExtension<PropertyDao, List<String>>(PropertyDao::class.java) {
            it.getProfiles(app)
        }
    }

    fun getLabels(app: String, profile: String): List<String> {
        return jdbi.withExtension<PropertyDao, List<String>>(PropertyDao::class.java) {
            it.getLabels(app, profile)
        }
    }

    fun upsertProperty(prop: Property) {
        jdbi.useExtension<PropertyDao, Unit>(PropertyDao::class.java) {
            it.upsertProperty(prop.applicationName, prop.profile, prop.label, prop.propertyKey, prop.propertyValue)
        }
    }

    fun deleteProperty(app: String, profile: String, label: String, key: String) {
        jdbi.useExtension<PropertyDao, Unit>(PropertyDao::class.java) {
            it.deleteProperty(app, profile, label, key)
        }
    }

    private fun convertToYaml(props: List<Property>): String {
        val map = mutableMapOf<String, Any>()
        props.forEach { prop ->
            val keys = prop.propertyKey.split(".")
            var current = map
            keys.forEachIndexed { i, k ->
                if (i == keys.lastIndex) {
                    current[k] = prop.propertyValue
                } else {
                    @Suppress("UNCHECKED_CAST")
                    current = current.getOrPut(k) { mutableMapOf<String, Any>() } as MutableMap<String, Any>
                }
            }
        }
        return Yaml().dump(map)
    }
}
```

---

## File: src/main/kotlin/com/config/controller/ApiController.kt
```kotlin
package com.config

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
```

---

## File: src/main/kotlin/com/config/controller/AdminController.kt
```kotlin
package com.config

import io.javalin.Javalin

fun setupAdminRoutes(app: Javalin, service: ConfigService) {
    app.get("/admin") { ctx ->
        ctx.html(adminPage())
    }

    app.get("/admin/properties") { ctx ->
        val app = ctx.queryParam("app")
        val profile = ctx.queryParam("profile")
        val label = ctx.queryParam("label")

        if (app.isNullOrBlank() || profile.isNullOrBlank()) {
            ctx.html(propertiesListHtml(emptyList()))
            return@get
        }

        val props = if (label.isNullOrBlank()) {
            service.getPropertiesByAppAndProfile(app, profile)
        } else {
            service.getProperties(app, profile, label)
        }
        ctx.html(propertiesListHtml(props))
    }

    app.post("/admin/properties") { ctx ->
        val prop = Property(
            applicationName = ctx.formParam("applicationName")!!,
            profile = ctx.formParam("profile")!!,
            label = ctx.formParam("label")!!,
            propertyKey = ctx.formParam("propertyKey")!!,
            propertyValue = ctx.formParam("propertyValue")!!
        )
        service.upsertProperty(prop)
        
        val props = service.getProperties(prop.applicationName, prop.profile, prop.label)
        ctx.html(propertiesListHtml(props))
    }

    app.put("/admin/properties") { ctx ->
        val prop = Property(
            applicationName = ctx.formParam("applicationName")!!,
            profile = ctx.formParam("profile")!!,
            label = ctx.formParam("label")!!,
            propertyKey = ctx.formParam("propertyKey")!!,
            propertyValue = ctx.formParam("propertyValue")!!
        )
        service.upsertProperty(prop)
        
        val props = service.getProperties(prop.applicationName, prop.profile, prop.label)
        ctx.html(propertiesListHtml(props))
    }

    app.delete("/admin/properties") { ctx ->
        val app = ctx.queryParam("app")!!
        val profile = ctx.queryParam("profile")!!
        val label = ctx.queryParam("label")!!
        val key = ctx.queryParam("key")!!
        
        service.deleteProperty(app, profile, label, key)
        
        val props = service.getProperties(app, profile, label)
        ctx.html(propertiesListHtml(props))
    }
}
```

---

## File: src/main/kotlin/com/config/views/HtmlViews.kt
```kotlin
package com.config

import kotlinx.html.*
import kotlinx.html.stream.appendHTML

fun adminPage(): String = buildString {
    appendHTML().html {
        head {
            title { +"Config Server Admin" }
            meta { charset = "UTF-8" }
            meta { name = "viewport"; content = "width=device-width, initial-scale=1.0" }
            link { rel = "stylesheet"; href = "https://cdn.jsdelivr.net/npm/@picocss/pico@1/css/pico.min.css" }
            script { src = "https://unpkg.com/htmx.org@1.9.10" }
            style {
                unsafe {
                    raw("""
                        .property-row { border-bottom: 1px solid #eee; padding: 1rem 0; }
                        .delete-btn { background: var(--del-color); }
                        .htmx-indicator { display: none; }
                        .htmx-request .htmx-indicator { display: inline; }
                        .filter-form { margin-bottom: 2rem; }
                        header { background: var(--primary); color: white; padding: 1rem; }
                    """)
                }
            }
        }
        body {
            header {
                h1 { +"Config Server Admin" }
            }
            main("container") {
                // Filter Section
                section("filter-form") {
                    h2 { +"View Configuration" }
                    form {
                        attributes["hx-get"] = "/admin/properties"
                        attributes["hx-target"] = "#properties-list"
                        attributes["hx-trigger"] = "change, submit"

                        div("grid") {
                            label {
                                +"Application"
                                input(type = InputType.text, name = "app") {
                                    required = true
                                    placeholder = "e.g., my-service"
                                }
                            }
                            label {
                                +"Profile"
                                input(type = InputType.text, name = "profile") {
                                    required = true
                                    placeholder = "e.g., production"
                                }
                            }
                            label {
                                +"Label (optional)"
                                input(type = InputType.text, name = "label") {
                                    placeholder = "e.g., master"
                                }
                            }
                        }
                        button(type = ButtonType.submit) { +"Load Properties" }
                    }
                }

                // Add New Property Section
                section {
                    h2 { +"Add New Property" }
                    form {
                        id = "add-form"
                        attributes["hx-post"] = "/admin/properties"
                        attributes["hx-target"] = "#properties-list"
                        attributes["hx-on::after-request"] = "this.reset()"

                        div("grid") {
                            label {
                                +"Application"
                                input(type = InputType.text, name = "applicationName") { required = true }
                            }
                            label {
                                +"Profile"
                                input(type = InputType.text, name = "profile") { required = true }
                            }
                            label {
                                +"Label"
                                input(type = InputType.text, name = "label") { required = true }
                            }
                        }
                        div("grid") {
                            label {
                                +"Property Key"
                                input(type = InputType.text, name = "propertyKey") {
                                    required = true
                                    placeholder = "e.g., database.url"
                                }
                            }
                            label {
                                +"Property Value"
                                input(type = InputType.text, name = "propertyValue") { required = true }
                            }
                        }
                        button(type = ButtonType.submit) { +"Add Property" }
                    }
                }

                // Properties List
                section {
                    h2 { +"Properties" }
                    div { id = "properties-list" }
                }
            }
        }
    }
}

fun propertiesListHtml(props: List<Property>): String = buildString {
    appendHTML().div {
        if (props.isEmpty()) {
            p { +"No properties found. Add some properties or change your filter." }
        } else {
            article {
                props.forEach { prop ->
                    div("property-row") {
                        attributes["id"] = "prop-${prop.applicationName}-${prop.profile}-${prop.label}-${prop.propertyKey}".replace(".", "-")
                        
                        div("grid") {
                            div {
                                strong { +"${prop.propertyKey}" }
                                br
                                small { +"${prop.applicationName} / ${prop.profile} / ${prop.label}" }
                            }
                            div {
                                form {
                                    style = "display: inline-block; width: 70%;"
                                    attributes["hx-put"] = "/admin/properties"
                                    attributes["hx-target"] = "#properties-list"
                                    
                                    hiddenInput(name = "applicationName") { value = prop.applicationName }
                                    hiddenInput(name = "profile") { value = prop.profile }
                                    hiddenInput(name = "label") { value = prop.label }
                                    hiddenInput(name = "propertyKey") { value = prop.propertyKey }
                                    
                                    input(type = InputType.text, name = "propertyValue") {
                                        value = prop.propertyValue
                                        style = "display: inline-block; width: 80%; margin: 0;"
                                    }
                                    button(type = ButtonType.submit) {
                                        style = "display: inline-block; width: 18%; margin-left: 2%;"
                                        +"Update"
                                    }
                                }
                            }
                            div {
                                button(classes = "delete-btn") {
                                    attributes["hx-delete"] = "/admin/properties?app=${prop.applicationName}&profile=${prop.profile}&label=${prop.label}&key=${prop.propertyKey}"
                                    attributes["hx-target"] = "#properties-list"
                                    attributes["hx-confirm"] = "Are you sure you want to delete this property?"
                                    +"Delete"
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
```

---

## File: src/main/kotlin/com/config/config/KoinModule.kt
```kotlin
package com.config

import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import org.jdbi.v3.core.Jdbi
import org.jdbi.v3.core.kotlin.KotlinPlugin
import org.jdbi.v3.sqlobject.SqlObjectPlugin
import org.jdbi.v3.sqlobject.kotlin.KotlinSqlObjectPlugin
import org.koin.dsl.module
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
            .installPlugin(SqlObjectPlugin())
            .installPlugin(KotlinSqlObjectPlugin())
    }
    single { ConfigService(get()) }
}
```

---

## File: README.md
```markdown
# Config Server

A centralized configuration management server built with Kotlin, Javalin, HTMX, and H2 database.

## Features

- Store and manage application configurations by application/profile/label
- REST API to serve configurations as YAML
- Modern web-based admin UI with HTMX for dynamic updates
- Add, edit, and delete configuration properties
- Filter and view configurations by application, profile, and label

## Tech Stack

- **Kotlin** - Programming language
- **Javalin 6.7.0** - Web framework
- **JDBI 3** - Database access
- **H2** - Embedded database
- **HikariCP** - Connection pooling
- **Koin** - Dependency injection
- **HTMX** - Dynamic UI updates
- **Pico CSS** - Minimal styling

## Getting Started

### Prerequisites

- JDK 17 or higher
- Gradle

### Running the Application

```bash
./gradlew run
```

The server will start on `http://localhost:7070`

- Admin UI: http://localhost:7070/admin
- API: http://localhost:7070/config/{app}/{profile}/{label}

### API Endpoints

```bash
# Get configuration as YAML
GET /config/{app}/{profile}/{label}
GET /config/{app}/{profile}

# Examples:
curl http://localhost:7070/config/my-service/production/master
curl http://localhost:7070/config/my-service/development
```

### Admin UI

Navigate to http://localhost:7070/admin to:

1. **View Properties**: Filter by application, profile, and label
2. **Add New Property**: Use the form to add configuration
3. **Edit Property**: Update values inline
4. **Delete Property**: Remove configurations with confirmation

## Database

The application uses an H2 embedded database stored in `./data/configdb.mv.db`

### Schema

Table: `properties`
- application_name (VARCHAR)
- profile (VARCHAR)
- label (VARCHAR)
- property_key (VARCHAR)
- property_value (TEXT)

Primary Key: (application_name, profile, label, property_key)

## Building

```bash
# Build the project
./gradlew build

# Run tests
./gradlew test

# Create distribution
./gradlew assembleDist
```

## License

MIT License
```

---

## File: .gitignore
```
# Gradle
.gradle/
build/
!gradle/wrapper/gradle-wrapper.jar

# IntelliJ IDEA
.idea/
*.iml
*.iws
*.ipr
out/

# Eclipse
.classpath
.project
.settings/
bin/

# VS Code
.vscode/

# macOS
.DS_Store

# Database
data/
*.db
*.mv.db
*.trace.db

# Logs
*.log

# OS
Thumbs.db
```

---

## How to Create the ZIP:

1. **Create the directory structure** as shown above
2. **Copy each file content** into its respective location
3. **Download Gradle wrapper** (or use existing):
   ```bash
   gradle wrapper --gradle-version 8.5
   ```
4. **ZIP the entire `config-server/` directory**

Alternatively, you can run this command in the project root to create a ZIP:
```bash
zip -r config-server.zip config-server/ -x "*/build/*" "*/.gradle/*" "*/data/*"
```

## Quick Start After Unzipping:

```bash
cd config-server
./gradlew run
```

Then open http://localhost:7070/admin in your browser!
