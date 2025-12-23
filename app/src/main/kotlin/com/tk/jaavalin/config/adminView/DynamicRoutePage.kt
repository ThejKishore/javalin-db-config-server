package com.tk.jaavalin.config.adminView

import kotlinx.html.*
import kotlinx.html.stream.appendHTML

// Dynamic Route Admin Page
fun dynamicRouteAdminPage(): String = buildString {
    appendHTML().div {
        pageHeader("Dynamic Route Admin", "Configure and manage dynamic routing rules")
        div {
            attributes["class"] = "bg-white rounded-b-lg shadow-md p-6"
            div {
                attributes["class"] = "grid grid-cols-1 lg:grid-cols-3 gap-6"

                // Route List
                div {
                    attributes["class"] = "lg:col-span-2"
                    h2 {
                        attributes["class"] = "text-2xl font-semibold text-gray-800 mb-4"
                        +"Active Routes"
                    }
                    div {
                        attributes["class"] = "space-y-4"
                        div {
                            attributes["class"] = "border border-gray-200 rounded-lg p-4 hover:shadow-md transition-shadow"
                            div {
                                attributes["class"] = "flex justify-between items-start"
                                div {
                                    h3 {
                                        attributes["class"] = "font-semibold text-gray-800"
                                        +"/api/users"
                                    }
                                    p {
                                        attributes["class"] = "text-sm text-gray-600 mt-1"
                                        +"Route to user service"
                                    }
                                }
                                button {
                                    attributes["class"] = "bg-red-600 text-white px-3 py-1 rounded text-sm hover:bg-red-700"
                                    +"Delete"
                                }
                            }
                        }
                        div {
                            attributes["class"] = "text-center py-8 text-gray-500"
                            +"No additional routes configured"
                        }
                    }
                }

                // Add Route Form
                div {
                    attributes["class"] = "lg:col-span-1"
                    div {
                        attributes["class"] = "bg-gray-50 rounded-lg p-6 sticky top-8"
                        h2 {
                            attributes["class"] = "text-xl font-semibold text-gray-800 mb-4"
                            +"Add New Route"
                        }
                        form {
                            attributes["class"] = "space-y-4"
                            div {
                                label {
                                    attributes["class"] = "block text-sm font-medium text-gray-700 mb-2"
                                    +"Path"
                                }
                                input(type = InputType.text) {
                                    required = true
                                    attributes["class"] = "w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-green-800"
                                    placeholder = "/api/resource"
                                }
                            }
                            div {
                                label {
                                    attributes["class"] = "block text-sm font-medium text-gray-700 mb-2"
                                    +"Target URL"
                                }
                                input(type = InputType.text) {
                                    required = true
                                    attributes["class"] = "w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-green-800"
                                    placeholder = "https://service.example.com"
                                }
                            }
                            button(type = ButtonType.submit) {
                                attributes["class"] = "w-full bg-green-800 text-white px-4 py-2 rounded-lg font-semibold hover:bg-green-900 transition-colors"
                                +"Add Route"
                            }
                        }
                    }
                }
            }
        }
    }
}
