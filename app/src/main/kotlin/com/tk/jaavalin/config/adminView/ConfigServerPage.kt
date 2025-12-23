package com.tk.jaavalin.config.adminView

import com.tk.jaavalin.config.adminView.UrlConstants.BASE_PATH
import com.tk.jaavalin.config.models.Property
import kotlinx.html.*
import kotlinx.html.stream.appendHTML
import kotlin.collections.forEach


// Config Server Admin Page
fun configServerAdminPage(): String = buildString {
    appendHTML().div {
        pageHeader("Config Server Admin", "Manage application configurations efficiently")

        div {
            attributes["class"] = Css.cardBody()
            div {
                attributes["class"] = Css.grid4()

                // Main Content Area
                div {
                    attributes["class"] = Css.gridColSpan3()

                    // Filter Section
                    div {
                        attributes["class"] = Css.filterSection()
                        h2 {
                            attributes["class"] = Css.headerSecondary()
                            +"View Configuration"
                        }
                        form {
                            attributes["hx-get"] = "${BASE_PATH}/properties"
                            attributes["hx-target"] = "#properties-list"
                            attributes["hx-trigger"] = "submit"
                            attributes["hx-swap"] = "innerHTML"

                            div {
                                attributes["class"] = Css.combine(Css.grid2(), "mb-4")
                                div {
                                    label {
                                        attributes["class"] = Css.formLabel()
                                        +"Application"
                                    }
                                    input(type = InputType.text, name = "app") {
                                        required = true
                                        placeholder = "e.g., my-service"
                                        attributes["class"] = Css.formInput()
                                    }
                                }
                                div {
                                    label {
                                        attributes["class"] = Css.formLabel()
                                        +"Profile"
                                    }
                                    input(type = InputType.text, name = "profile") {
                                        required = true
                                        placeholder = "e.g., production"
                                        attributes["class"] = Css.formInput()
                                    }
                                }
                            }
                            div {
                                attributes["class"] = Css.flexGap2()
                                button(type = ButtonType.submit) {
                                    attributes["class"] = Css.btnPrimary()
                                    +"Search"
                                }
                            }
                        }
                    }

                    // Properties List
                    div {
                        attributes["class"] = Css.combine(Css.cardSm() , " border border-gray-200")
                        h2 {
                            attributes["class"] = Css.headerSecondary()
                            +"Properties"
                        }
                        div { id = "properties-list" }
                    }
                }

                // Side Drawer - Add New Property
                div {
                    attributes["class"] = "lg:col-span-1"
                    div {
                        attributes["class"] = Css.cardSticky()
                        h2 {
                            attributes["class"] = Css.headerTertiary()
                            +"Add New Property"
                        }
                        form {
                            id = "add-form"
                            attributes["hx-post"] = "${BASE_PATH}/properties"
                            attributes["hx-target"] = "#properties-list"
                            attributes["hx-swap"] = "innerHTML"

                            div {
                                attributes["class"] = Css.spaceY4()
                                div {
                                    label {
                                        attributes["class"] = Css.formLabel()
                                        +"Application"
                                    }
                                    input(type = InputType.text, name = "applicationName") {
                                        required = true
                                        attributes["class"] = Css.formInput()
                                    }
                                }
                                div {
                                    label {
                                        attributes["class"] = Css.formLabel()
                                        +"Profile"
                                    }
                                    input(type = InputType.text, name = "profile") {
                                        required = true
                                        attributes["class"] = Css.formInput()
                                    }
                                }
                                div {
                                    label {
                                        attributes["class"] = Css.formLabel()
                                        +"Property Key"
                                    }
                                    input(type = InputType.text, name = "propertyKey") {
                                        required = true
                                        placeholder = "e.g., database.url"
                                        attributes["class"] = Css.formInput()
                                    }
                                }
                                div {
                                    label {
                                        attributes["class"] = Css.formLabel()
                                        +"Property Value"
                                    }
                                    input(type = InputType.text, name = "propertyValue") {
                                        required = true
                                        attributes["class"] = Css.formInput()
                                    }
                                }
                            }
                            div {
                                attributes["class"] = "flex gap-2 mt-4"
                                button(type = ButtonType.submit) {
                                    attributes["class"] = Css.btnSubmit()
                                    +"Add"
                                }
                                button(type = ButtonType.reset) {
                                    attributes["class"] = Css.btnReset()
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


// Helper functions for property editing (from your original example)
fun editPropertyValueHtml(app: String, profile: String, key: String, value: String): String = buildString {
    appendHTML().div {
        id = "value-view-${app}-${profile}-${key}".replace(".", "-")
        form {
            attributes["hx-put"] = "${BASE_PATH}/properties"
            attributes["hx-target"] = "#value-view-${app}-${profile}-${key}".replace(".", "-")
            attributes["hx-swap"] = "outerHTML"

            hiddenInput(name = "applicationName") { this.value = app }
            hiddenInput(name = "profile") { this.value = profile }
            hiddenInput(name = "propertyKey") { this.value = key }

            div {
                attributes["class"] = "flex gap-2"
                input(type = InputType.text, name = "propertyValue") {
                    this.value = value
                    attributes["class"] = "flex-1 px-3 py-2 border border-green-800 rounded-lg focus:ring-2 focus:ring-green-800 focus:border-transparent text-sm"
                    attributes["autofocus"] = "autofocus"
                }
                button(type = ButtonType.submit) {
                    attributes["class"] = "bg-green-800 text-white px-3 py-2 rounded text-sm font-semibold hover:bg-green-900 transition-colors whitespace-nowrap"
                    +"Update"
                }
                button(type = ButtonType.button) {
                    attributes["class"] = "bg-gray-500 text-white px-3 py-2 rounded text-sm font-semibold hover:bg-gray-600 transition-colors whitespace-nowrap"
                    attributes["hx-get"] = "${BASE_PATH}/properties/cancel?app=${app}&profile=${profile}&key=${key}&value=${value}"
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
        attributes["class"] = "cursor-pointer text-gray-700 hover:text-green-800 break-all"
        attributes["hx-get"] = "${BASE_PATH}/properties/edit?app=${app}&profile=${profile}&key=${key}&value=${value}"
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
                attributes["class"] = divHorizontalScrollCss()
                table {
                    attributes["class"] = tableCss()
                    thead {
                        tr {
                            attributes["class"] = tableHeaderRowCss()
                            th {
                                attributes["class"] = tableHeaderLeftAlignedCss()
                                +"Property Key"
                            }
                            th {
                                attributes["class"] = tableHeaderLeftAlignedCss()
                                +"Value"
                            }
                            th {
                                attributes["class"] = tableHeaderCenterAlignedCss()
                                +"Actions"
                            }
                        }
                    }
                    tbody {
                        props.forEach { prop ->
                            tr {
                                attributes["class"] = tableBodyRowCss()
                                attributes["id"] = "prop-${prop.applicationName}-${prop.profile}-${prop.propertyKey}".replace(".", "-")

                                td {
                                    attributes["class"] = "px-4 py-3 text-sm text-gray-900 font-medium break-all"
                                    +prop.propertyKey
                                }

                                td {
                                    attributes["class"] = "px-4 py-3 text-sm"
                                    div {
                                        id = "value-view-${prop.applicationName}-${prop.profile}-${prop.propertyKey}".replace(".", "-")
                                        attributes["class"] = "cursor-pointer text-gray-700 hover:text-green-800 break-all"
                                        attributes["hx-get"] = "${BASE_PATH}/properties/edit?app=${prop.applicationName}&profile=${prop.profile}&key=${prop.propertyKey}&value=${prop.propertyValue}"
                                        attributes["hx-target"] = "#value-view-${prop.applicationName}-${prop.profile}-${prop.propertyKey}".replace(".", "-")
                                        attributes["hx-swap"] = "outerHTML"
                                        +prop.propertyValue
                                    }
                                }

                                td {
                                    attributes["class"] = "px-4 py-3 text-center"
                                    button {
                                        attributes["class"] = "bg-red-600 text-white px-3 py-1 rounded text-sm font-semibold hover:bg-red-700 transition-colors"
                                        attributes["hx-delete"] = "${BASE_PATH}/properties?app=${prop.applicationName}&profile=${prop.profile}&key=${prop.propertyKey}"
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

