package com.pearls.fashion.model

import androidx.compose.ui.graphics.Color

data class FashionDesignItem(
    val id: String,
    val title: String,
    val category: String,
    val fabricNote: String,
    val priceTag: String,
    val swatchColor: Color,
    val accentColor: Color,
    val isBespoke: Boolean = false
)

data class AtelierService(
    val title: String,
    val subtitle: String
)

object PearlsSampleData {
    val categories = listOf(
        "All",
        "Couture",
        "Bridal",
        "Prêt-à-Porter",
        "Silk",
        "Custom"
    )

    val designs = listOf(
        FashionDesignItem(
            id = "nacre-gown",
            title = "Nacre Draped Gown",
            category = "Couture",
            fabricNote = "Mulberry Silk & Hand-Sewn Pearls",
            priceTag = "$1,480",
            swatchColor = Color(0xFFF3ECE2),
            accentColor = Color(0xFFC8A97E),
            isBespoke = true
        ),
        FashionDesignItem(
            id = "organza-cape",
            title = "Ivory Organza Cape",
            category = "Bridal",
            fabricNote = "Sheer French Organza",
            priceTag = "$920",
            swatchColor = Color(0xFFFAF6F0),
            accentColor = Color(0xFFD8B4A6),
            isBespoke = true
        ),
        FashionDesignItem(
            id = "champagne-corset",
            title = "Champagne Silk Corset",
            category = "Silk",
            fabricNote = "Satin Duchesse & Boning",
            priceTag = "$540",
            swatchColor = Color(0xFFEBDCCB),
            accentColor = Color(0xFF8C6D46)
        ),
        FashionDesignItem(
            id = "oyster-trench",
            title = "Oyster Linen Trench",
            category = "Prêt-à-Porter",
            fabricNote = "Tailored Belgian Linen",
            priceTag = "$680",
            swatchColor = Color(0xFFE4DCD2),
            accentColor = Color(0xFF5C5550)
        )
    )

    val services = listOf(
        AtelierService(
            title = "Custom Measurements",
            subtitle = "Tailored to your exact silhouette"
        ),
        AtelierService(
            title = "Fabric Swatches",
            subtitle = "Order silk & organza samples"
        ),
        AtelierService(
            title = "Designer Consult",
            subtitle = "1-on-1 virtual atelier fitting"
        )
    )
}
