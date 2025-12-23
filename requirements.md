Create a htmx file using the kotlin-html-dsl library.

Ensure that the file is valid HTML Layout that uses the htmx library and tailwind css with primary color as green-800 or green-900.
The Layout should be responsive and mobile friendly.
The Menu should be mobile friendly and should have a link to the home page.
The Menu should have a dropdown for larger screens and a hamburger menu for smaller screens.
The Menu should have a search bar for larger screens and a search icon for smaller screens.

The file should be named index.html.

The menu should be a dropdown menu.
The dropdown menu should have a maximum width of 200px and should be positioned below the menu button.
The dropdown menu should have a link to the home page.
The dropdown menu should have a maximum height of 300px and should be scrollable if the content exceeds the height.
The dropdown menu should have a link to the about page.
The dropdown menu should have a link to the Feature Flag Admin page.
The dropdown menu should have a link to the Config Server Admin page.
The dropdown menu should have a link to the Dynamic Route Admin page.
The dropdown menu should have a link to the contact page.

The Feature Flag Admin page link on click should display the feature flags admin page in middle of the screen.
The Feateture Flags Admin page must have two tabs, one for User Management and one more for Group Management.

The Config Server Admin page link on click should display the config server admin page in middle of the screen.

### Example HTML page is shown below:
```kotlin
import com.tk.jaavalin.config.models.Property
import kotlinx.html.*
import kotlinx.html.stream.appendHTML

fun adminPage(): String = buildString {
    appendHTML().html {
        head {
            title { +"Config Server Admin" }
            meta { charset = "UTF-8" }
            meta { name = "viewport"; content = "width=device-width, initial-scale=1.0" }
            script { src = "https://cdn.tailwindcss.com" }
            script { src = "https://unpkg.com/htmx.org@1.9.10" }
            style {
                unsafe {
                    raw("""
                        .htmx-indicator { display: none; }
                        .htmx-request .htmx-indicator { display: inline; }
                        input:focus, textarea:focus {
                            outline: none;
                            ring: 2px;
                            ring-color: rgb(20, 83, 77);
                        }
                        button:focus {
                            outline: none;
                            ring: 2px;
                            ring-color: rgb(20, 83, 77);
                        }
                    """)
                }
            }
        }
        body {
            attributes["class"] = "bg-gray-50"
            // Header
            div {
                attributes["class"] = "bg-green-800 shadow-lg"
                div {
                    attributes["class"] = "max-w-7xl mx-auto px-4 py-6 sm:px-6 lg:px-8"
                    h1 {
                        attributes["class"] = "text-4xl font-bold text-white"
                        +"Config Server Admin"
                    }
                    p {
                        attributes["class"] = "text-jade-100 mt-1"
                        +"Manage application configurations efficiently"
                    }
                }
            }

            // Main Content
            div {
                attributes["class"] = "max-w-7xl mx-auto px-4 py-8 sm:px-6 lg:px-8"
                div {
                    attributes["class"] = "grid grid-cols-1 lg:grid-cols-4 gap-8"

                    // Main Content Area
                    div {
                        attributes["class"] = "lg:col-span-3"

                        // Filter Section
                        div {
                            attributes["class"] = "bg-white rounded-lg shadow-md p-6 mb-8"
                            h2 {
                                attributes["class"] = "text-2xl font-semibold text-gray-800 mb-4"
                                +"View Configuration"
                            }
                            form {
                                attributes["hx-get"] = "/plt/configserver/admin/properties"
                                attributes["hx-target"] = "#properties-list"
                                attributes["hx-trigger"] = "submit"
                                attributes["hx-swap"] = "innerHTML"

                                div {
                                    attributes["class"] = "grid grid-cols-1 md:grid-cols-3 gap-4 mb-4"
                                    div {
                                        label {
                                            attributes["class"] = "block text-sm font-medium text-gray-700 mb-2"
                                            +"Application"
                                        }
                                        input(type = InputType.text, name = "app") {
                                            required = true
                                            placeholder = "e.g., my-service"
                                            attributes["class"] = "w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-jade-800"
                                        }
                                    }
                                div {
                                    label {
                                        attributes["class"] = "block text-sm font-medium text-gray-700 mb-2"
                                        +"Profile"
                                    }
                                    input(type = InputType.text, name = "profile") {
                                        required = true
                                        placeholder = "e.g., production"
                                        attributes["class"] = "w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-jade-800"
                                    }
                                }
                            }
                            div {
                                attributes["class"] = "flex gap-2"
                                button(type = ButtonType.submit) {
                                    attributes["class"] = "bg-green-800 text-white px-6 py-2 rounded-lg font-semibold hover:bg-green-900 transition-colors"
                                    +"Search"
                                }
                                }
                            }
                        }

                        // Properties List
                        div {
                            attributes["class"] = "bg-white rounded-lg shadow-md p-6"
                            h2 {
                                attributes["class"] = "text-2xl font-semibold text-gray-800 mb-4"
                                +"Properties"
                            }
                            div { id = "properties-list" }
                        }
                    }

                    // Side Drawer - Add New Property
                    div {
                        attributes["class"] = "lg:col-span-1"
                        div {
                            attributes["class"] = "bg-white rounded-lg shadow-md p-6 sticky top-8"
                            h2 {
                                attributes["class"] = "text-xl font-semibold text-gray-800 mb-4"
                                +"Add New Property"
                            }
                            form {
                                id = "add-form"
                                attributes["hx-post"] = "/plt/configserver/admin/properties"
                                attributes["hx-target"] = "#properties-list"
                                attributes["hx-swap"] = "innerHTML"

                                div {
                                    attributes["class"] = "space-y-4"
                                    div {
                                        label {
                                            attributes["class"] = "block text-sm font-medium text-gray-700 mb-2"
                                            +"Application"
                                        }
                                        input(type = InputType.text, name = "applicationName") {
                                            required = true
                                            attributes["class"] = "w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-jade-800"
                                        }
                                    }
                                    div {
                                        label {
                                            attributes["class"] = "block text-sm font-medium text-gray-700 mb-2"
                                            +"Profile"
                                        }
                                        input(type = InputType.text, name = "profile") {
                                            required = true
                                            attributes["class"] = "w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-jade-800"
                                        }
                                    }
                                    div {
                                        label {
                                            attributes["class"] = "block text-sm font-medium text-gray-700 mb-2"
                                            +"Property Key"
                                        }
                                        input(type = InputType.text, name = "propertyKey") {
                                            required = true
                                            placeholder = "e.g., database.url"
                                            attributes["class"] = "w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-jade-800"
                                        }
                                    }
                                    div {
                                        label {
                                            attributes["class"] = "block text-sm font-medium text-gray-700 mb-2"
                                            +"Property Value"
                                        }
                                        input(type = InputType.text, name = "propertyValue") {
                                            required = true
                                            attributes["class"] = "w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-jade-800"
                                        }
                                    }
                                }
                                div {
                                    attributes["class"] = "flex gap-2 mt-4"
                                    button(type = ButtonType.submit) {
                                        attributes["class"] = "flex-1 bg-green-800 text-white px-4 py-2 rounded-lg font-semibold hover:bg-green-900 transition-colors text-sm"
                                        +"Add"
                                    }
                                    button(type = ButtonType.reset) {
                                        attributes["class"] = "flex-1 bg-gray-500 text-white px-4 py-2 rounded-lg font-semibold hover:bg-gray-600 transition-colors text-sm"
                                        +"Clear"
                                    }
                                }
                                script {
                                    unsafe {
                                        raw("""
                                            htmx.on('#add-form', 'htmx:afterSwap', function() {
                                                document.getElementById('add-form').reset();
                                            });
                                        """)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

fun editPropertyValueHtml(app: String, profile: String, key: String, value: String): String = buildString {
    appendHTML().div {
        id = "value-view-${app}-${profile}-${key}".replace(".", "-")
        form {
            attributes["hx-put"] = "/plt/configserver/admin/properties"
            attributes["hx-target"] = "#value-view-${app}-${profile}-${key}".replace(".", "-")
            attributes["hx-swap"] = "outerHTML"

            hiddenInput(name = "applicationName") { this.value = app }
            hiddenInput(name = "profile") { this.value = profile }
            hiddenInput(name = "propertyKey") { this.value = key }

            div {
                attributes["class"] = "flex gap-2"
                input(type = InputType.text, name = "propertyValue") {
                    this.value = value
                    attributes["class"] = "flex-1 px-3 py-2 border border-jade-800 rounded-lg focus:ring-2 focus:ring-jade-800 focus:border-transparent text-sm"
                    attributes["autofocus"] = "autofocus"
                }
                button(type = ButtonType.submit) {
                    attributes["class"] = "bg-green-800 text-white px-3 py-2 rounded text-sm font-semibold hover:bg-green-900 transition-colors whitespace-nowrap"
                    +"Update"
                }
                button(type = ButtonType.button) {
                    attributes["class"] = "bg-gray-500 text-white px-3 py-2 rounded text-sm font-semibold hover:bg-gray-600 transition-colors whitespace-nowrap"
                    attributes["hx-get"] = "/plt/configserver/admin/properties/cancel?app=${app}&profile=${profile}&key=${key}&value=${value}"
                    attributes["hx-target"] = "#value-view-${app}-${profile}-${key}".replace(".", "-")
                    attributes["hx-swap"] = "outerHTML"
                    +"Cancel"
                }
            }
        }
    }
}

fun cancelEditPropertyValueHtml(app: String, profile: String, key: String, value: String): String = buildString {
    appendHTML().div {
        id = "value-view-${app}-${profile}-${key}".replace(".", "-")
        attributes["class"] = "cursor-pointer text-gray-700 hover:text-jade-800 break-all"
        attributes["hx-get"] = "/plt/configserver/admin/properties/edit?app=${app}&profile=${profile}&key=${key}&value=${value}"
        attributes["hx-target"] = "#value-view-${app}-${profile}-${key}".replace(".", "-")
        attributes["hx-swap"] = "outerHTML"
        +value
    }
}

fun propertiesListHtml(props: List<Property>): String = buildString {
    appendHTML().div {
        if (props.isEmpty()) {
            div {
                attributes["class"] = "text-center py-12"
                p {
                    attributes["class"] = "text-gray-500 text-lg"
                    +"No properties found. Add some properties or change your filter."
                }
            }
        } else {
            div {
                attributes["class"] = "overflow-x-auto"
                table {
                    attributes["class"] = "w-full border-collapse"
                    thead {
                        tr {
                            attributes["class"] = "bg-green-50 border-b-2 border-jade-800"
                            th {
                                attributes["class"] = "px-4 py-3 text-left text-sm font-semibold text-jade-800"
                                +"Property Key"
                            }
                            th {
                                attributes["class"] = "px-4 py-3 text-left text-sm font-semibold text-jade-800"
                                +"Value"
                            }
                            th {
                                attributes["class"] = "px-4 py-3 text-center text-sm font-semibold text-jade-800"
                                +"Actions"
                            }
                        }
                    }
                    tbody {
                        props.forEach { prop ->
                            tr {
                                attributes["class"] = "border-b border-gray-200 hover:bg-gray-50 transition-colors"
                                attributes["id"] = "prop-${prop.applicationName}-${prop.profile}-${prop.propertyKey}".replace(".", "-")

                                // Property Key
                                td {
                                    attributes["class"] = "px-4 py-3 text-sm text-gray-900 font-medium break-all"
                                    +prop.propertyKey
                                }

                                // Value (editable on click)
                                td {
                                    attributes["class"] = "px-4 py-3 text-sm"

                                    div {
                                        id = "value-view-${prop.applicationName}-${prop.profile}-${prop.propertyKey}".replace(".", "-")
                                        attributes["class"] = "cursor-pointer text-gray-700 hover:text-jade-800 break-all"
                                        attributes["hx-get"] = "/plt/configserver/admin/properties/edit?app=${prop.applicationName}&profile=${prop.profile}&key=${prop.propertyKey}&value=${prop.propertyValue}"
                                        attributes["hx-target"] = "#value-view-${prop.applicationName}-${prop.profile}-${prop.propertyKey}".replace(".", "-")
                                        attributes["hx-swap"] = "outerHTML"
                                        +prop.propertyValue
                                    }
                                }


                                // Delete Button
                                td {
                                    attributes["class"] = "px-4 py-3 text-center"
                                    button {
                                        attributes["class"] = "bg-red-600 text-white px-3 py-1 rounded text-sm font-semibold hover:bg-red-700 transition-colors"
                                        attributes["hx-delete"] = "/plt/configserver/admin/properties?app=${prop.applicationName}&profile=${prop.profile}&key=${prop.propertyKey}"
                                        attributes["hx-target"] = "#prop-${prop.applicationName}-${prop.profile}-${prop.propertyKey}".replace(".", "-")
                                        attributes["hx-swap"] = "delete swap:1s"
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
}
```

