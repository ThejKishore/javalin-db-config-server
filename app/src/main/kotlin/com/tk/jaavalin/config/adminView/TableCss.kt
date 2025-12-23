package com.tk.jaavalin.config.adminView

object TableCss

fun divHorizontalScrollCss(): String = "overflow-x-auto"

fun tableCss(): String = "w-full border-collapse"

fun tableBodyRowCss(): String = "border-b border-gray-200 hover:bg-gray-50 transition-colors"

fun tableHeaderRowCss(): String = "bg-green-50 border-b-2 border-green-800"

fun tableHeaderCenterAlignedCss(): String = "px-4 py-3 text-center text-sm font-semibold text-green-800"

fun tableHeaderLeftAlignedCss(): String = "px-4 py-3 text-left text-sm font-semibold text-green-800"