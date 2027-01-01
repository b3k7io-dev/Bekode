package com.bekode.app.data

@kotlinx.serialization.Serializable
enum class ThemePalette {
    BLUE,
    MONOCHROME,
    RED,
    GREEN,
    YELLOW;

    companion object {
        fun fromStored(value: String?): ThemePalette = when (value?.uppercase()) {
            "BLUE", "OCEAN", "INDIGO", "LAVENDER", "TEAL" -> BLUE
            "MONOCHROME", "SLATE" -> MONOCHROME
            "RED", "ORCHID", "ROSE", "CORAL" -> RED
            "GREEN", "LIME", "FOREST" -> GREEN
            "YELLOW", "AMBER" -> YELLOW
            else -> BLUE
        }
    }
}
