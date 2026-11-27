package com.example.model

import com.example.localization.LocalizedText
import com.example.localization.localized

enum class DietarySection(
    val id: String,
    val title: LocalizedText
) {
    ALL(
        id = "all",
        title = localized(en = "All", hi = "सभी")
    ),
    VEG(
        id = "veg",
        title = localized(en = "Veg", hi = "शाकाहारी")
    ),
    NON_VEG(
        id = "non_veg",
        title = localized(en = "Non-Veg", hi = "मांसाहारी")
    )
}
