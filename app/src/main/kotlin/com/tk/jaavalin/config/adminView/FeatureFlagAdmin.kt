package com.tk.jaavalin.config.adminView

import kotlinx.html.*
import kotlinx.html.stream.appendHTML


// Feature Flags Admin Page with Tabs
fun featureFlagsAdminPage(): String = buildString {
    appendHTML().div {
        pageHeader("Feature Flags Admin", "Manage feature flags for your application")

        // Tabs
        div {
            attributes["class"] = "bg-white shadow-md"
            div {
                attributes["class"] = "max-w-7xl mx-auto"
                div {
                    attributes["class"] = "flex border-b border-gray-200"
                    button {
                        id = "user-tab"
                        attributes["class"] = "flex-1 px-6 py-4 text-center font-semibold text-green-800 border-b-2 border-green-800 bg-green-50"
                        attributes["onclick"] = "switchTab('user')"
                        +"User Management"
                    }
                    button {
                        id = "group-tab"
                        attributes["class"] = "flex-1 px-6 py-4 text-center font-semibold text-gray-600 hover:text-green-800 hover:bg-gray-50"
                        attributes["onclick"] = "switchTab('group')"
                        +"Group Management"
                    }
                }
            }
        }

        // Tab Content
        div {
            attributes["class"] = "bg-white rounded-b-lg shadow-md p-6"

            // User Management Tab
            div {
                id = "user-content"
                attributes["class"] = "tab-content"
                h2 {
                    attributes["class"] = "text-2xl font-semibold text-gray-800 mb-6"
                    +"User Feature Flags"
                }
                form {
                    attributes["class"] = "space-y-4 mb-6"
                    div {
                        attributes["class"] = "grid grid-cols-1 md:grid-cols-2 gap-4"
                        div {
                            label {
                                attributes["class"] = "block text-sm font-medium text-gray-700 mb-2"
                                +"User ID"
                            }
                            input(type = InputType.text) {
                                attributes["class"] = "w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-green-800"
                                placeholder = "Enter user ID"
                            }
                        }
                        div {
                            label {
                                attributes["class"] = "block text-sm font-medium text-gray-700 mb-2"
                                +"Feature Flag"
                            }
                            input(type = InputType.text) {
                                attributes["class"] = "w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-green-800"
                                placeholder = "Enter feature flag name"
                            }
                        }
                    }
                    button(type = ButtonType.submit) {
                        attributes["class"] = "bg-green-800 text-white px-6 py-2 rounded-lg font-semibold hover:bg-green-900 transition-colors"
                        +"Add Flag"
                    }
                }
                div {
                    attributes["class"] = "border rounded-lg p-4"
                    p {
                        attributes["class"] = "text-gray-500 text-center"
                        +"No user feature flags configured"
                    }
                }
            }

            // Group Management Tab
            div {
                id = "group-content"
                attributes["class"] = "tab-content hidden"
                h2 {
                    attributes["class"] = "text-2xl font-semibold text-gray-800 mb-6"
                    +"Group Feature Flags"
                }
                form {
                    attributes["class"] = "space-y-4 mb-6"
                    div {
                        attributes["class"] = "grid grid-cols-1 md:grid-cols-2 gap-4"
                        div {
                            label {
                                attributes["class"] = "block text-sm font-medium text-gray-700 mb-2"
                                +"Group Name"
                            }
                            input(type = InputType.text) {
                                attributes["class"] = "w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-green-800"
                                placeholder = "Enter group name"
                            }
                        }
                        div {
                            label {
                                attributes["class"] = "block text-sm font-medium text-gray-700 mb-2"
                                +"Feature Flag"
                            }
                            input(type = InputType.text) {
                                attributes["class"] = "w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-green-800"
                                placeholder = "Enter feature flag name"
                            }
                        }
                    }
                    button(type = ButtonType.submit) {
                        attributes["class"] = "bg-green-800 text-white px-6 py-2 rounded-lg font-semibold hover:bg-green-900 transition-colors"
                        +"Add Flag"
                    }
                }
                div {
                    attributes["class"] = "border rounded-lg p-4"
                    p {
                        attributes["class"] = "text-gray-500 text-center"
                        +"No group feature flags configured"
                    }
                }
            }
        }

        script {
            unsafe {
                raw("""
                    function switchTab(tab) {
                        const userTab = document.getElementById('user-tab');
                        const groupTab = document.getElementById('group-tab');
                        const userContent = document.getElementById('user-content');
                        const groupContent = document.getElementById('group-content');
                        
                        if (tab === 'user') {
                            userTab.classList.add('text-green-800', 'border-b-2', 'border-green-800', 'bg-green-50');
                            userTab.classList.remove('text-gray-600');
                            groupTab.classList.remove('text-green-800', 'border-b-2', 'border-green-800', 'bg-green-50');
                            groupTab.classList.add('text-gray-600');
                            userContent.classList.remove('hidden');
                            groupContent.classList.add('hidden');
                        } else {
                            groupTab.classList.add('text-green-800', 'border-b-2', 'border-green-800', 'bg-green-50');
                            groupTab.classList.remove('text-gray-600');
                            userTab.classList.remove('text-green-800', 'border-b-2', 'border-green-800', 'bg-green-50');
                            userTab.classList.add('text-gray-600');
                            groupContent.classList.remove('hidden');
                            userContent.classList.add('hidden');
                        }
                    }
                """)
            }
        }
    }
}


