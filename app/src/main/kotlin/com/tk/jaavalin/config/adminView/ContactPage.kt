package com.tk.jaavalin.config.adminView

import kotlinx.html.*
import kotlinx.html.stream.appendHTML

// Contact Page
fun contactPage(): String = buildString {
    appendHTML().div {
        div {
            attributes["class"] = "bg-white rounded-lg shadow-md p-8"
            h1 {
                attributes["class"] = "text-4xl font-bold text-green-800 mb-4"
                +"Contact Us"
            }
            form {
                attributes["class"] = "space-y-6 mt-6"
                div {
                    label {
                        attributes["class"] = "block text-sm font-medium text-gray-700 mb-2"
                        +"Name"
                    }
                    input(type = InputType.text) {
                        required = true
                        attributes["class"] = "w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-green-800"
                        placeholder = "Your name"
                    }
                }
                div {
                    label {
                        attributes["class"] = "block text-sm font-medium text-gray-700 mb-2"
                        +"Email"
                    }
                    input(type = InputType.email) {
                        required = true
                        attributes["class"] = "w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-green-800"
                        placeholder = "your.email@example.com"
                    }
                }
                div {
                    label {
                        attributes["class"] = "block text-sm font-medium text-gray-700 mb-2"
                        +"Message"
                    }
                    textArea {
                        required = true
                        rows = "5"
                        attributes["class"] = "w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-green-800"
                        placeholder = "Your message"
                    }
                }
                button(type = ButtonType.submit) {
                    attributes["class"] = "bg-green-800 text-white px-6 py-3 rounded-lg font-semibold hover:bg-green-900 transition-colors"
                    +"Send Message"
                }
            }
        }
    }
}
