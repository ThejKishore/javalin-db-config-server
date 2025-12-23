# Kotlin CSS Functions Usage Guide

## Overview

Instead of using long Tailwind CSS class strings or a separate CSS file, we use Kotlin functions in `Css.kt` that return pre-defined CSS class strings. This provides:

✅ **Type Safety** - IDE autocomplete and compile-time checking
✅ **Consistency** - Same styling across all pages
✅ **Maintainability** - Change once, update everywhere
✅ **Readability** - Clear, semantic function names
✅ **Pure Kotlin** - No external CSS files needed

## Setup

Create `Css.kt` in your project (see the `css_kotlin_functions` artifact).

## Basic Usage

### Before (Long Tailwind Classes):
```kotlin
div {
    attributes["class"] = "bg-white rounded-lg shadow-md p-8 text-center"
    h1 {
        attributes["class"] = "text-4xl font-bold text-green-800 mb-4"
        +"Welcome"
    }
}
```

### After (Kotlin Functions):
```kotlin
div {
    attributes["class"] = Css.cardCentered()
    h1 {
        attributes["class"] = Css.headerPrimary()
        +"Welcome"
    }
}
```

## Common Patterns

### 1. Navigation
```kotlin
nav {
    attributes["class"] = Css.navPrimary()
    div {
        attributes["class"] = Css.navContainer()
        a {
            attributes["class"] = Css.navBrand()
            +"My App"
        }
    }
}
```

### 2. Buttons
```kotlin
// Primary button
button {
    attributes["class"] = Css.btnPrimary()
    +"Save"
}

// Small primary button
button {
    attributes["class"] = Css.btnPrimarySm()
    +"Submit"
}

// Danger/Delete button
button {
    attributes["class"] = Css.btnDanger()
    +"Delete"
}
```

### 3. Forms
```kotlin
form {
    div {
        label {
            attributes["class"] = Css.formLabel()
            +"Email"
        }
        input(type = InputType.email) {
            attributes["class"] = Css.formInput()
            placeholder = "your@email.com"
        }
    }
    button(type = ButtonType.submit) {
        attributes["class"] = Css.btnPrimary()
        +"Submit"
    }
}
```

### 4. Cards
```kotlin
div {
    attributes["class"] = Css.card()
    h2 {
        attributes["class"] = Css.headerSecondary()
        +"Card Title"
    }
    p {
        attributes["class"] = Css.textSecondary()
        +"Card content here"
    }
}
```

### 5. Tables
```kotlin
div {
    attributes["class"] = Css.tableContainer()
    table {
        attributes["class"] = Css.table()
        thead {
            tr {
                attributes["class"] = Css.tableHeader()
                th {
                    attributes["class"] = Css.tableTh()
                    +"Column 1"
                }
            }
        }
        tbody {
            tr {
                attributes["class"] = Css.tableRow()
                td {
                    attributes["class"] = Css.tableCell()
                    +"Data"
                }
            }
        }
    }
}
```

### 6. Grids
```kotlin
// 3-column grid
div {
    attributes["class"] = Css.grid3()
    div { +"Column 1" }
    div { +"Column 2" }
    div { +"Column 3" }
}

// Main content + sidebar
div {
    attributes["class"] = Css.grid4()
    div {
        attributes["class"] = Css.gridColSpan3()
        +"Main content"
    }
    div {
        attributes["class"] = "lg:col-span-1"
        +"Sidebar"
    }
}
```

## Combining Classes

Use `Css.combine()` to merge multiple CSS functions:

```kotlin
// Combine predefined classes
button {
    attributes["class"] = Css.combine(Css.btnPrimarySm(), "whitespace-nowrap")
    +"Action"
}

// Combine with additional Tailwind utilities
div {
    attributes["class"] = Css.combine(Css.card(), "mt-4", "mb-8")
    +"Content"
}
```

## Extension Functions (Optional)

You can use the extension functions for cleaner syntax:

```kotlin
// Using extension function
div {
    attributes.css { Css.card() }
    +"Content"
}

// With additional classes
div {
    attributes.css({ Css.card() }, "mt-4", "shadow-xl")
    +"Content"
}
```

## Complete Example

```kotlin
fun userProfilePage(): String = buildString {
    appendHTML().div {
        // Header
        div {
            attributes["class"] = Css.cardHeader()
            div {
                attributes["class"] = Css.pageHeaderContainer()
                h1 {
                    attributes["class"] = Css.headerWhite()
                    +"User Profile"
                }
                p {
                    attributes["class"] = Css.subheader()
                    +"Manage your account settings"
                }
            }
        }
        
        // Main Content
        div {
            attributes["class"] = Css.cardBody()
            div {
                attributes["class"] = Css.grid2()
                
                // Form
                div {
                    form {
                        attributes["class"] = Css.spaceY4()
                        
                        div {
                            label {
                                attributes["class"] = Css.formLabel()
                                +"Full Name"
                            }
                            input(type = InputType.text) {
                                attributes["class"] = Css.formInput()
                                placeholder = "John Doe"
                            }
                        }
                        
                        div {
                            label {
                                attributes["class"] = Css.formLabel()
                                +"Email"
                            }
                            input(type = InputType.email) {
                                attributes["class"] = Css.formInput()
                                placeholder = "john@example.com"
                            }
                        }
                        
                        div {
                            attributes["class"] = Css.flexGap2()
                            button(type = ButtonType.submit) {
                                attributes["class"] = Css.btnPrimary()
                                +"Save Changes"
                            }
                            button(type = ButtonType.reset) {
                                attributes["class"] = Css.btnSecondary()
                                +"Cancel"
                            }
                        }
                    }
                }
                
                // Info Card
                div {
                    attributes["class"] = Css.cardFeature()
                    h3 {
                        attributes["class"] = Css.headerTertiary()
                        +"Account Info"
                    }
                    p {
                        attributes["class"] = Css.textSecondary()
                        +"Member since 2024"
                    }
                }
            }
        }
    }
}
```

## Quick Reference

### Navigation
- `Css.navPrimary()` - Primary nav bar
- `Css.navContainer()` - Nav container with max-width
- `Css.navBrand()` - Brand/logo styling
- `Css.dropdownMenu()` - Dropdown menu
- `Css.dropdownItem()` - Dropdown item

### Buttons
- `Css.btnPrimary()` - Primary button (large)
- `Css.btnPrimarySm()` - Primary button (small)
- `Css.btnSecondary()` - Secondary button
- `Css.btnDanger()` - Danger/delete button

### Forms
- `Css.formInput()` - Input field
- `Css.formLabel()` - Form label
- `Css.formTextarea()` - Textarea

### Cards
- `Css.card()` - Standard card
- `Css.cardHeader()` - Colored header
- `Css.cardBody()` - Card body
- `Css.cardFeature()` - Feature card with hover

### Layout
- `Css.pageContainer()` - Page container
- `Css.grid2()` - 2-column grid
- `Css.grid3()` - 3-column grid
- `Css.grid4()` - 4-column grid

### Headers
- `Css.headerPrimary()` - h1 style
- `Css.headerSecondary()` - h2 style
- `Css.headerTertiary()` - h3 style

### Tables
- `Css.table()` - Table
- `Css.tableHeader()` - Table header row
- `Css.tableTh()` - Table header cell
- `Css.tableRow()` - Table body row
- `Css.tableCell()` - Table cell

### Text
- `Css.textPrimary()` - Primary text
- `Css.textSecondary()` - Secondary text
- `Css.textMuted()` - Muted text

## Benefits Over CSS File

1. **No Build Process** - Works with Tailwind CDN
2. **Type Safety** - Compile-time checking
3. **IDE Support** - Autocomplete and refactoring
4. **Kotlin Native** - Same language as your code
5. **Easy to Extend** - Just add new functions
6. **Testable** - Can unit test CSS generation

## Adding Custom Classes

Simply add new functions to `Css.kt`:

```kotlin
object Css {
    // ... existing functions ...
    
    fun myCustomButton(): String = "bg-blue-500 text-white px-4 py-2 rounded hover:bg-blue-600"
    
    fun myCustomCard(): String = "bg-gradient-to-r from-purple-400 to-pink-600 p-8 rounded-xl"
}
```

Then use them:

```kotlin
button {
    attributes["class"] = Css.myCustomButton()
    +"Click Me"
}
```