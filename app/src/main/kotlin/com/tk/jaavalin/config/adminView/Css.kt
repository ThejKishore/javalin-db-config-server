package com.tk.jaavalin.config.adminView

/**
 * CSS utility functions using Tailwind CSS classes
 * Provides type-safe, reusable CSS class strings throughout the application
 */
object Css {

    // ========== Navigation ==========
    fun navPrimary(): String = "bg-green-800 shadow-lg"
    fun navContainer(): String = "max-w-7xl mx-auto px-4 sm:px-6 lg:px-8"
    fun navFlex(): String = "flex justify-between items-center h-16"
    fun navBrand(): String = "text-white text-xl font-bold"
    fun navMenuDesktop(): String = "hidden md:flex items-center space-x-4"
    fun navMenuMobile(): String = "md:hidden flex items-center space-x-2"

    // ========== Dropdown ==========
    fun dropdownContainer(): String = "relative"
    fun dropdownMenu(): String = "dropdown-menu absolute right-0 mt-2 w-52 bg-white rounded-lg shadow-lg z-50 max-h-80 overflow-y-auto"
    fun dropdownItem(): String = "block px-4 py-2 text-gray-800 hover:bg-green-50 transition-colors"

    // ========== Mobile Menu ==========
    fun mobileMenu(): String = "mobile-menu md:hidden py-4"
    fun mobileMenuItem(): String = "block px-4 py-2 text-white hover:bg-green-900 rounded transition-colors"

    // ========== Buttons ==========
    fun btnPrimary(): String = "bg-green-800 text-white px-6 py-2 rounded-lg font-semibold hover:bg-green-900 transition-colors"
    fun btnPrimarySm(): String = "bg-green-800 text-white px-4 py-2 rounded-lg font-semibold hover:bg-green-900 transition-colors text-sm"
    fun btnSecondary(): String = "bg-gray-500 text-white px-6 py-2 rounded-lg font-semibold hover:bg-gray-600 transition-colors"
    fun btnSecondarySm(): String = "bg-gray-500 text-white px-4 py-2 rounded-lg font-semibold hover:bg-gray-600 transition-colors text-sm"
    fun btnDanger(): String = "bg-red-600 text-white px-3 py-1 rounded text-sm font-semibold hover:bg-red-700 transition-colors"
    fun btnDropdown(): String = "bg-green-900 text-white px-4 py-2 rounded-lg hover:bg-green-950 transition-colors flex items-center"
    fun btnIcon(): String = "text-white p-2"
    fun btnSubmit(): String = "flex-1 ${btnPrimarySm()}"
    fun btnReset(): String = "flex-1 ${btnSecondarySm()}"

    // ========== Search ==========
    fun searchInput(): String = "px-4 py-2 rounded-lg border-none focus:ring-2 focus:ring-green-900 w-64"
    fun searchInputMobile(): String = "w-full px-4 py-2 rounded-lg border-none focus:ring-2 focus:ring-green-900"
    fun searchContainer(): String = "desktop-search relative"

    // ========== Forms ==========
    fun formInput(): String = "w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-green-800"
    fun formInputSm(): String = "flex-1 px-3 py-2 border border-green-800 rounded-lg focus:ring-2 focus:ring-green-800 focus:border-transparent text-sm"
    fun formLabel(): String = "block text-sm font-medium text-gray-700 mb-2"
    fun formTextarea(): String = "w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-green-800"

    // ========== Cards ==========
    fun card(): String = "bg-white rounded-lg shadow-md p-8"
    fun cardSm(): String = "bg-white rounded-lg shadow-md p-6"
    fun cardHeader(): String = "bg-green-800 shadow-lg rounded-t-lg"
    fun cardBody(): String = "bg-white rounded-b-lg shadow-md p-6"
    fun cardFeature(): String = "p-6 border border-green-200 rounded-lg hover:shadow-lg transition-shadow"
    fun cardSticky(): String = "bg-gray-50 rounded-lg p-6 sticky top-8"
    fun cardBorder(): String = "border border-gray-200 rounded-lg p-4 hover:shadow-md transition-shadow"

    // ========== Headers ==========
    fun headerPrimary(): String = "text-4xl font-bold text-green-800 mb-4"
    fun headerSecondary(): String = "text-2xl font-semibold text-gray-800 mb-4"
    fun headerTertiary(): String = "text-xl font-semibold text-gray-800 mb-4"
    fun headerWhite(): String = "text-4xl font-bold text-white"
    fun subheader(): String = "text-green-100 mt-1"

    // ========== Page Layout ==========
    fun pageContainer(): String = "max-w-7xl mx-auto px-4 py-8 sm:px-6 lg:px-8"
    fun pageHeaderContainer(): String = "max-w-7xl mx-auto px-4 py-6 sm:px-6 lg:px-8"
    fun pageBody(): String = "bg-gray-50 min-h-screen"

    // ========== Grid Layouts ==========
    fun grid2(): String = "grid grid-cols-1 md:grid-cols-2 gap-4"
    fun grid3(): String = "grid grid-cols-1 md:grid-cols-3 gap-6"
    fun grid4(): String = "grid grid-cols-1 lg:grid-cols-4 gap-8"
    fun gridMainSidebar(): String = "grid grid-cols-1 lg:grid-cols-3 gap-6"
    fun gridColSpan2(): String = "lg:col-span-2"
    fun gridColSpan3(): String = "lg:col-span-3"

    // ========== Tables ==========
    fun tableContainer(): String = "overflow-x-auto"
    fun table(): String = "w-full border-collapse"
    fun tableHeader(): String = "bg-green-50 border-b-2 border-green-800"
    fun tableTh(): String = "px-4 py-3 text-left text-sm font-semibold text-green-800"
    fun tableThCenter(): String = "px-4 py-3 text-center text-sm font-semibold text-green-800"
    fun tableRow(): String = "border-b border-gray-200 hover:bg-gray-50 transition-colors"
    fun tableCell(): String = "px-4 py-3 text-sm text-gray-900 font-medium break-all"
    fun tableCellNormal(): String = "px-4 py-3 text-sm"
    fun tableCellCenter(): String = "px-4 py-3 text-center"

    // ========== Tabs ==========
    fun tabsContainer(): String = "flex border-b border-gray-200"
    fun tabButton(): String = "flex-1 px-6 py-4 text-center font-semibold text-gray-600 hover:text-green-800 hover:bg-gray-50"
    fun tabButtonActive(): String = "flex-1 px-6 py-4 text-center font-semibold text-green-800 border-b-2 border-green-800 bg-green-50"
    fun tabContent(): String = "tab-content"
    fun tabContentHidden(): String = "tab-content hidden"

    // ========== Text Styles ==========
    fun textPrimary(): String = "text-gray-600 text-lg"
    //"text-gray-600 text-lg mb-6"
    fun textSecondary(): String = "text-gray-600"
    fun textMuted(): String = "text-gray-500"
    fun textCenterMuted(): String = "text-center py-8 text-gray-500"
    fun textEditable(): String = "cursor-pointer text-gray-700 hover:text-green-800 break-all"

    // ========== Spacing ==========
    fun spaceY2(): String = "space-y-2"
    fun spaceY4(): String = "space-y-4"
    fun spaceY6(): String = "space-y-6"

    // ========== Flex Utilities ==========
    fun flexGap2(): String = "flex gap-2"
    fun flexGap4(): String = "flex gap-4"
    fun flexCenter(): String = "flex items-center"
    fun flexBetween(): String = "flex justify-between items-start"

    // ========== Section Styles ==========
    fun filterSection(): String = "bg-gray-50 rounded-lg p-6 mb-8"
    fun borderSection(): String = "border rounded-lg p-4"

    // ========== Empty State ==========
    fun emptyState(): String = "text-center py-12"
    fun emptyStateText(): String = "text-gray-500 text-lg"

    // ========== Lists ==========
    fun listStyled(): String = "list-disc list-inside text-gray-600 space-y-2"

    // ========== Responsive Utilities ==========
    fun desktopOnly(): String = "hidden md:block"
    fun mobileOnly(): String = "md:hidden"

    // ========== Transitions ==========
    fun transitionColors(): String = "transition-colors duration-200"
    fun transitionShadow(): String = "transition-shadow duration-200"
    fun transitionAll(): String = "transition-all duration-200"

    // ========== Combined Utility Functions ==========

    /**
     * Common button combinations
     */
    fun btnPrimaryFull(): String = "${btnPrimary()} w-full"
    fun btnSecondaryFull(): String = "${btnSecondary()} w-full"

    /**
     * Common input combinations
     */
    fun formInputWithMargin(): String = "${formInput()} mb-4"

    /**
     * Common text combinations
     */
    fun textCentered(): String = "text-center"
    fun textCenteredPrimary(): String = "${textCentered()} ${textPrimary()}"

    /**
     * Common card combinations
     */
    fun cardCentered(): String = "${card()} ${textCentered()}"

    /**
     * Utility for hidden elements that can be toggled
     */
    fun hidden(): String = "hidden"

    /**
     * Combine multiple CSS classes
     */
    fun combine(vararg classes: String): String = classes.joinToString(" ")
}

// ========== Extension Functions for Common Patterns ==========

/**
 * Extension function to easily apply CSS classes
 */
fun MutableMap<String, String>.css(cssFunction: () -> String) {
    this["class"] = cssFunction()
}

/**
 * Extension function to combine CSS with additional classes
 */
fun MutableMap<String, String>.css(cssFunction: () -> String, vararg additionalClasses: String) {
    this["class"] = Css.combine(cssFunction(), *additionalClasses)
}