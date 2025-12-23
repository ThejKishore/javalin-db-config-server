package com.tk.jaavalin.config.adminView

import com.tk.jaavalin.config.adminView.UrlConstants.BASE_PATH
import kotlinx.html.*
import kotlinx.html.stream.appendHTML

fun indexPage(): String = buildString {
    appendHTML().html {
        head {
            title { +"Admin Portal" }
            meta { charset = "UTF-8" }
            meta { name = "viewport"; content = "width=device-width, initial-scale=1.0" }
            script { src = "https://cdn.tailwindcss.com" }
            script { src = "https://unpkg.com/htmx.org@1.9.10" }
            style {
                unsafe {
                    raw("""
                        .dropdown-menu { display: none; }
                        .dropdown-menu.active { display: block; }
                        .mobile-menu { display: none; }
                        .mobile-menu.active { display: block; }
                        input:focus, textarea:focus, button:focus {
                            outline: none;
                            ring: 2px;
                            ring-color: rgb(20, 83, 45);
                        }
                        @media (max-width: 768px) {
                            .desktop-search { display: none; }
                            .mobile-search-icon { display: block; }
                        }
                        @media (min-width: 769px) {
                            .desktop-search { display: block; }
                            .mobile-search-icon { display: none; }
                            .hamburger { display: none; }
                        }
                    """)
                }
            }
        }
        body {
            attributes["class"] = Css.pageBody()

            // Navigation Header
            nav {
                attributes["class"] = Css.navPrimary()
                div {
                    attributes["class"] = Css.navContainer()
                    div {
                        attributes["class"] = Css.navFlex()

                        // Logo/Brand
                        div {
                            attributes["class"] = Css.flexCenter()
                            a {
                                href = "#"
                                attributes["class"] = Css.navBrand()
                                attributes["hx-get"] = "/home"
                                attributes["hx-target"] = "#main-content"
                                attributes["hx-swap"] = "innerHTML"
                                +"Admin Portal"
                            }
                        }

                        // Desktop Menu
                        div {
                            attributes["class"] = Css.navMenuDesktop()

                            // Search Bar (Desktop)
                            div {
                                attributes["class"] = Css.searchContainer()
                                input(type = InputType.search) {
                                    placeholder = "Search..."
                                    attributes["class"] = Css.searchInput()
                                }
                            }

                            // Dropdown Menu Button
                            div {
                                attributes["class"] = Css.dropdownContainer()
                                button {
                                    id = "dropdown-button"
                                    attributes["class"] = Css.btnDropdown()
                                    attributes["onclick"] = "toggleDropdown()"
                                    +"Menu "
                                    span {
                                        attributes["class"] = "ml-2"
                                        +"▼"
                                    }
                                }

                                // Dropdown Menu
                                div {
                                    id = "dropdown-menu"
                                    attributes["class"] = Css.dropdownMenu()
                                    div {
                                        attributes["class"] = "py-2"
                                        a {
                                            href = "#"
                                            attributes["class"] = Css.dropdownItem()
                                            attributes["hx-get"] = "${BASE_PATH}/feature-flags-admin"
                                            attributes["hx-target"] = "#main-content"
                                            attributes["hx-swap"] = "innerHTML"
                                            attributes["onclick"] = "toggleDropdown()"
                                            +"Feature Flag Admin"
                                        }
                                        a {
                                            href = "#"
                                            attributes["class"] = Css.dropdownItem()
                                            attributes["hx-get"] = "${BASE_PATH}/config-server-admin"
                                            attributes["hx-target"] = "#main-content"
                                            attributes["hx-swap"] = "innerHTML"
                                            attributes["onclick"] = "toggleDropdown()"
                                            +"Config Server Admin"
                                        }
                                        a {
                                            href = "#"
                                            attributes["class"] = Css.dropdownItem()
                                            attributes["hx-get"] = "${BASE_PATH}/dynamic-route-admin"
                                            attributes["hx-target"] = "#main-content"
                                            attributes["hx-swap"] = "innerHTML"
                                            attributes["onclick"] = "toggleDropdown()"
                                            +"Dynamic Route Admin"
                                        }
                                        a {
                                            href = "#"
                                            attributes["class"] = Css.dropdownItem()
                                            attributes["hx-get"] = "${BASE_PATH}/contact"
                                            attributes["hx-target"] = "#main-content"
                                            attributes["hx-swap"] = "innerHTML"
                                            attributes["onclick"] = "toggleDropdown()"
                                            +"Contact"
                                        }
                                    }
                                }
                            }
                        }

                        // Mobile Menu Button and Search Icon
                        div {
                            attributes["class"] = Css.navMenuMobile()

                            // Mobile Search Icon
                            button {
                                attributes["class"] = Css.combine(Css.btnIcon(), "mobile-search-icon")
                                attributes["onclick"] = "toggleMobileSearch()"
                                +"🔍"
                            }

                            // Hamburger Button
                            button {
                                id = "hamburger-button"
                                attributes["class"] = Css.combine(Css.btnIcon(), "hamburger")
                                attributes["onclick"] = "toggleMobileMenu()"
                                +"☰"
                            }
                        }
                    }

                    // Mobile Search Bar
                    div {
                        id = "mobile-search"
                        attributes["class"] = Css.mobileMenu()
                        input(type = InputType.search) {
                            placeholder = "Search..."
                            attributes["class"] = Css.searchInputMobile()
                        }
                    }

                    // Mobile Menu
                    div {
                        id = "mobile-menu"
                        attributes["class"] = Css.mobileMenu()
                        div {
                            attributes["class"] = Css.spaceY2()
                            a {
                                href = "#"
                                attributes["class"] = Css.mobileMenuItem()
                                attributes["hx-get"] = "${BASE_PATH}/feature-flags-admin"
                                attributes["hx-target"] = "#main-content"
                                attributes["hx-swap"] = "innerHTML"
                                attributes["onclick"] = "toggleMobileMenu()"
                                +"Feature Flag Admin"
                            }
                            a {
                                href = "#"
                                attributes["class"] = Css.mobileMenuItem()
                                attributes["hx-get"] = "${BASE_PATH}/config-server-admin"
                                attributes["hx-target"] = "#main-content"
                                attributes["hx-swap"] = "innerHTML"
                                attributes["onclick"] = "toggleMobileMenu()"
                                +"Config Server Admin"
                            }
                            a {
                                href = "#"
                                attributes["class"] = Css.mobileMenuItem()
                                attributes["hx-get"] = "${BASE_PATH}/dynamic-route-admin"
                                attributes["hx-target"] = "#main-content"
                                attributes["hx-swap"] = "innerHTML"
                                attributes["onclick"] = "toggleMobileMenu()"
                                +"Dynamic Route Admin"
                            }
                            a {
                                href = "#"
                                attributes["class"] = Css.mobileMenuItem()
                                attributes["hx-get"] = "${BASE_PATH}/contact"
                                attributes["hx-target"] = "#main-content"
                                attributes["hx-swap"] = "innerHTML"
                                attributes["onclick"] = "toggleMobileMenu()"
                                +"Contact"
                            }
                        }
                    }
                }
            }

            // Main Content Area
            div {
                id = "main-content"
                attributes["class"] = Css.pageContainer()

                // Welcome Content
                div {
                    attributes["class"] = Css.cardCentered()
                    h1 {
                        attributes["class"] = Css.headerPrimary()
                        +"Welcome to Admin Portal"
                    }
                    p {
                        attributes["class"] = Css.textPrimary()
                        +"Select an option from the menu to get started"
                    }
                }
            }

            // JavaScript for Menu Toggles
            script {
                unsafe {
                    raw("""
                        function toggleDropdown() {
                            const menu = document.getElementById('dropdown-menu');
                            menu.classList.toggle('active');
                        }
                        
                        function toggleMobileMenu() {
                            const menu = document.getElementById('mobile-menu');
                            menu.classList.toggle('active');
                        }
                        
                        function toggleMobileSearch() {
                            const search = document.getElementById('mobile-search');
                            search.classList.toggle('active');
                        }
                        
                        // Close dropdown when clicking outside
                        document.addEventListener('click', function(event) {
                            const dropdown = document.getElementById('dropdown-menu');
                            const button = document.getElementById('dropdown-button');
                            if (dropdown && button && !button.contains(event.target) && !dropdown.contains(event.target)) {
                                dropdown.classList.remove('active');
                            }
                        });
                    """)
                }
            }
        }
    }
}