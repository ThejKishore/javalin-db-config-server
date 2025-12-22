package com.tk.jaavalin.config


import com.tk.jaavalin.config.models.Property
import com.tk.jaavalin.log
import org.jdbi.v3.core.Jdbi
import org.yaml.snakeyaml.Yaml

class ConfigService(private val jdbi: Jdbi) {
    init {
        jdbi.withHandle<Unit, Exception> {
            it.execute(
                """
        CREATE TABLE IF NOT EXISTS properties (
            application_name VARCHAR(255) NOT NULL,
            profile VARCHAR(255) NOT NULL,
            property_key VARCHAR(255) NOT NULL,
            property_value TEXT NOT NULL,
            PRIMARY KEY (application_name, profile, property_key)
        )
    """
            )
        }
    }


    fun getPropertiesAsYamlByAppAndProfile(app: String, profile: String): String {
        val props = jdbi.withHandle<List<Property>, Exception> {
            it.createQuery(
                """ SELECT application_name as applicationName, profile, property_key as propertyKey, property_value as propertyValue 
                                      FROM properties 
                                      WHERE application_name = :app AND profile = :profile"""
            )
                .bind("app", app)
                .bind("profile", profile)
                .mapTo(Property::class.java)
                .list()
        }
        return convertToYaml(props)
    }

    fun getProperties(app: String, profile: String) = jdbi.withHandle<List<Property>, Exception> {
        it.createQuery(
            """ SELECT application_name as applicationName, profile, property_key as propertyKey, property_value as propertyValue 
                                  FROM properties 
                                  WHERE application_name = :app AND profile = :profile """
        )
            .bind("app", app)
            .bind("profile", profile)
            .mapTo(Property::class.java)
            .list()
    }

    fun getPropertiesByAppAndProfile(app: String, profile: String) = jdbi.withHandle<List<Property>, Exception> {
        it.createQuery(
            """ SELECT application_name as applicationName, profile, property_key as propertyKey, property_value as propertyValue 
                                  FROM properties 
                                  WHERE application_name = :app AND profile = :profile"""
        )
            .bind("app", app)
            .bind("profile", profile)
            .mapTo(Property::class.java)
            .list()
    }

    fun getAllApplications() = jdbi.withHandle<List<String>, Exception> {
        it.createQuery("SELECT DISTINCT application_name FROM properties ORDER BY application_name")
            .mapTo(String::class.java)
            .list()
    }

    fun getProfiles(app: String) = jdbi.withHandle<List<String>, Exception> {
        it.createQuery("SELECT DISTINCT profile FROM properties WHERE application_name = :app ORDER BY profile")
            .bind("app", app)
            .mapTo(String::class.java)
            .list()
    }


    fun insertProperty(prop: Property) = jdbi.withHandle<Unit, Exception> {
        // Insert new property
        val execute = it.createUpdate(
            """INSERT INTO properties (application_name, profile, property_key, property_value)
                   VALUES (:applicationName, :profile, :propertyKey, :propertyValue)"""
        )
            .bind("applicationName", prop.applicationName)
            .bind("profile", prop.profile)
            .bind("propertyKey", prop.propertyKey)
            .bind("propertyValue", prop.propertyValue)
            .execute()
        log.info("Inserted property: $prop successfully: $execute")
    }

    fun updateProperty(prop: Property) = jdbi.withHandle<Unit, Exception> {
        // Update the property
        val execute = it.createUpdate(
            """update properties 
                |     set property_value = :propertyValue 
                |     where application_name = :applicationName 
                |     and profile = :profile 
                |     and property_key = :propertyKey""".trimMargin()
        )
            .bind("applicationName", prop.applicationName)
            .bind("profile", prop.profile)
            .bind("propertyKey", prop.propertyKey)
            .bind("propertyValue", prop.propertyValue)
            .execute()
        log.info("updated property: $prop successfully: $execute")
    }

    fun deleteProperty(app: String, profile: String, key: String) = jdbi.withHandle<Unit, Exception> {
        it.createUpdate("""DELETE FROM properties WHERE application_name = :app AND profile = :profile AND property_key = :key""")
            .bind("app", app)
            .bind("profile", profile)
            .bind("key", key)
            .execute()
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

        val options = org.yaml.snakeyaml.DumperOptions()
        options.defaultFlowStyle = org.yaml.snakeyaml.DumperOptions.FlowStyle.BLOCK
        options.isPrettyFlow = true
        val yaml = Yaml(options)
        return yaml.dump(map)
    }
}