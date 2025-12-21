package com.tk.jaavalin.config


import com.tk.jaavalin.config.models.Property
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
            label VARCHAR(255) NOT NULL,
            property_key VARCHAR(255) NOT NULL,
            property_value TEXT NOT NULL,
            PRIMARY KEY (application_name, profile, label, property_key)
        )
    """
            )
        }
    }

    fun getPropertiesAsYaml(app: String, profile: String, label: String): String {
        val props = jdbi.withHandle<List<Property>, Exception> {
            it.createQuery(
                """ SELECT application_name, profile, label, property_key, property_value 
                                      FROM properties 
                                      WHERE application_name = :app AND profile = :profile AND label = :label """
            )
                .bind("app", app)
                .bind("profile", profile)
                .bind("label", label)
                .mapTo(Property::class.java)
                .list()
        }
        return convertToYaml(props)
    }

    fun getPropertiesAsYamlByAppAndProfile(app: String, profile: String): String {
        val props = jdbi.withHandle<List<Property>, Exception> {
            it.createQuery(
                """ SELECT application_name, profile, label, property_key, property_value 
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

    fun getProperties(app: String, profile: String, label: String) = jdbi.withHandle<List<Property>, Exception> {
        it.createQuery(
            """ SELECT application_name, profile, label, property_key, property_value 
                                  FROM properties 
                                  WHERE application_name = :app AND profile = :profile AND label = :label """
        )
            .bind("app", app)
            .bind("profile", profile)
            .bind("label", label)
            .mapTo(Property::class.java)
            .list()
    }

    fun getPropertiesByAppAndProfile(app: String, profile: String) = jdbi.withHandle<List<Property>, Exception> {
        it.createQuery(
            """ SELECT application_name, profile, label, property_key, property_value 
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

    fun getLabels(app: String, profile: String) = jdbi.withHandle<List<String>, Exception> {
        it.createQuery("SELECT DISTINCT label FROM properties WHERE application_name = :app AND profile = :profile ORDER BY label")
            .bind("app", app)
            .bind("profile", profile)
            .mapTo(String::class.java)
            .list()
    }


    fun upsertProperty(prop: Property) = jdbi.withHandle<Unit, Exception> {
        // Check if property exists
        val exists = it.createQuery(
            "SELECT COUNT(*) FROM properties WHERE application_name = :app AND profile = :profile AND label = :label AND property_key = :key"
        )
            .bind("app", prop.applicationName)
            .bind("profile", prop.profile)
            .bind("label", prop.label)
            .bind("key", prop.propertyKey)
            .mapTo(Int::class.java)
            .first() > 0

        if (exists) {
            // Update existing property
            it.createUpdate(
                """UPDATE properties 
                   SET property_value = :propertyValue 
                   WHERE application_name = :applicationName 
                   AND profile = :profile 
                   AND label = :label 
                   AND property_key = :propertyKey"""
            )
                .bind("propertyValue", prop.propertyValue)
                .bind("applicationName", prop.applicationName)
                .bind("profile", prop.profile)
                .bind("label", prop.label)
                .bind("propertyKey", prop.propertyKey)
                .execute()
        } else {
            // Insert new property
            it.createUpdate(
                """INSERT INTO properties (application_name, profile, label, property_key, property_value)
                   VALUES (:applicationName, :profile, :label, :propertyKey, :propertyValue)"""
            )
                .bind("applicationName", prop.applicationName)
                .bind("profile", prop.profile)
                .bind("label", prop.label)
                .bind("propertyKey", prop.propertyKey)
                .bind("propertyValue", prop.propertyValue)
                .execute()
        }
    }

    fun deleteProperty(app: String, profile: String, label: String, key: String) = jdbi.withHandle<Unit, Exception> {
        it.createUpdate("""DELETE FROM properties WHERE application_name = :app AND profile = :profile AND label = :label AND property_key = :key""")
            .bind("app", app)
            .bind("profile", profile)
            .bind("label", label)
            .bind("key", key)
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