package com.tk.jaavalin.config.adminView

import kotlinx.html.*

fun FlowContent.pageHeader( title: String , description: String) {
    div {
        h1 {
            attributes["class"] = Css.headerPrimary()
            +title
        }
        p {
            attributes["class"] = Css.combine(Css.textSecondary() , " text-lg mb-6")
            +description
        }
    }
}


fun FlowContent.pageHeaderGreen( title: String , description: String) {
    div {
        attributes["class"] = "bg-green-800 shadow-lg rounded-t-lg"
        div {
            attributes["class"] = "max-w-7xl mx-auto px-4 py-6 sm:px-6 lg:px-8"
            h1 {
                attributes["class"] = "text-4xl font-bold text-white"
                +title
            }
            p {
                attributes["class"] = "text-green-100 mt-1"
                +description
            }
        }
    }
}



