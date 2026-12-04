package org.muhna.catalagocerrado

data class ImageSource(
    val path: String, // Nome do arquivo em res/drawable (ex: "embirucu_pelado1")
    val credit: String = ""
)

data class Plant(
    val id: String,
    val title: String,
    val scientificName: String,
    val description: String,
    val mainImage: ImageSource,
    val gallery: List<ImageSource> = emptyList()
)

// Define as áreas clicáveis para os quadros que têm múltiplas folhas
data class ClickableArea(
    val plantId: String,
    val xPercent: Float,       // Centro X da folha (0.0f a 1.0f)
    val yPercent: Float,       // Centro Y da folha (0.0f a 1.0f)
    val widthPercent: Float,   // Raio horizontal (largura da oval)
    val heightPercent: Float   // Raio vertical (altura da oval)
)

data class Frame(
    val id: Int,
    val title: String,
    val isSinglePlant: Boolean,
    val singlePlantId: String? = null,
    val backgroundImageRes: String, // Nome da imagem do quadro completo
    val clickableAreas: List<ClickableArea> = emptyList()
)