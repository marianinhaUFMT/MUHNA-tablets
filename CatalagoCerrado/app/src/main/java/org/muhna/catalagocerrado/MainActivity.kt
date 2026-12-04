package org.muhna.catalagocerrado

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.foundation.Canvas
import androidx.compose.ui.graphics.drawscope.Stroke
import kotlin.math.pow
import kotlin.math.sqrt

val CorFundo = Color(0xFFFDF8E8)
val CorTextoPrincipal = Color(0xFF3A4A3A)
val CorDestaque = Color(0xFFD48C3C)
val CorHeader = Color(0xFF5E7A5A)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                CatalogoApp()
            }
        }
    }
}

@Composable
fun CatalogoApp() {
    var currentFrame by remember { mutableStateOf<Frame?>(null) }
    var activePlant by remember { mutableStateOf<Plant?>(null) }

    // MANTEM A TELA ATIVA ENQUANTO O APP ESTIVER ABERTO
    val context = LocalContext.current
    DisposableEffect(Unit) {
        val window = (context as? ComponentActivity)?.window
        window?.addFlags(android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)

        onDispose {
            // Remove a flag caso a activity mude ou seja destruída
            window?.clearFlags(android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        }
    }
    // ---------------------------------------------------------------

    Surface(modifier = Modifier.fillMaxSize(), color = CorFundo) {
        if (currentFrame == null) {
            MainGalleryScreen(onFrameClick = { selectedFrame -> currentFrame = selectedFrame })
        } else {
            FrameDetailScreen(
                frame = currentFrame!!,
                onBackClick = { currentFrame = null },
                onPlantSelect = { activePlant = it }
            )
        }

        activePlant?.let { plant ->
            PlantModal(plant = plant, onDismiss = { activePlant = null })
        }
    }
}

// 1. TELA PRINCIPAL CORRIGIDA: Exibe a imagem da parede real e detecta qual quadro foi tocado
@Composable
fun MainGalleryScreen(onFrameClick: (Frame) -> Unit) {
    val context = LocalContext.current

    Column(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(CorHeader)
                .statusBarsPadding() // NOVO: Empurra o conteúdo para baixo da barra de notificações
                .padding(horizontal = 24.dp, vertical = 20.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Plantas do Cerrado", fontSize = 28.sp, color = Color.White, fontWeight = FontWeight.Bold)
                Text("Toque em um quadro na parede para explorar.", fontSize = 14.sp, color = Color.White)
            }
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            val wallResId = context.resources.getIdentifier("parede_quadros", "drawable", context.packageName)

            if (wallResId != 0) {

                Box(
                    modifier = Modifier
                        .fillMaxHeight(0.95f)
                        .aspectRatio(0.56f)
                ) {

                    Image(
                        painter = painterResource(id = wallResId),
                        contentDescription = "Parede de Quadros do Museu",
                        modifier = Modifier
                            .matchParentSize()
                            .clip(RoundedCornerShape(8.dp))
                            .pointerInput(Unit) {
                                detectTapGestures { offset ->

                                    val xTouchPercent = offset.x / size.width
                                    val yTouchPercent = offset.y / size.height

                                    println("MAPEAMENTO PAREDE -> FrameArea(ID_DO_QUADRO, ${String.format("%.2ff", xTouchPercent)}, ${String.format("%.2ff", yTouchPercent)}, 0.22f, 0.13f),")

                                    val clickedFrameArea =
                                        CerradoRepository.mainWallFrames.firstOrNull { area ->

                                            val xMin = area.xPercent - area.widthPercent / 2
                                            val xMax = area.xPercent + area.widthPercent / 2
                                            val yMin = area.yPercent - area.heightPercent / 2
                                            val yMax = area.yPercent + area.heightPercent / 2

                                            xTouchPercent in xMin..xMax &&
                                                    yTouchPercent in yMin..yMax
                                        }

                                    clickedFrameArea?.let { area ->
                                        CerradoRepository.frames
                                            .firstOrNull { it.id == area.frameId }
                                            ?.let(onFrameClick)
                                    }
                                }
                            },
                        contentScale = ContentScale.Fit
                    )

                    Canvas(
                        modifier = Modifier.matchParentSize()
                    ) {

                        CerradoRepository.mainWallFrames.forEach { area ->

                            val largura = size.width * area.widthPercent
                            val altura = size.height * area.heightPercent

                            val centroX = size.width * area.xPercent
                            val centroY = size.height * area.yPercent

                            drawRect(
                                color = Color.Red,
                                topLeft = Offset(
                                    centroX - largura / 2,
                                    centroY - altura / 2
                                ),
                                size = androidx.compose.ui.geometry.Size(
                                    largura,
                                    altura
                                ),
                                style = Stroke(width = 4.dp.toPx())
                            )
                        }
                    }
                }
            }
        }
    }
}

// 2. TELA DO QUADRO: Exibe o quadro focado e calcula o clique na folha
@Composable
fun FrameDetailScreen(frame: Frame, onBackClick: () -> Unit, onPlantSelect: (Plant) -> Unit) {
    val context = LocalContext.current

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(CorHeader)
                .statusBarsPadding() // NOVO: Evita que o botão "Voltar" fique espremido no topo
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = onBackClick,
                colors = ButtonDefaults.buttonColors(containerColor = CorDestaque),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp) // Mais fácil de tocar
            ) {
                Text("← Voltar", fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(frame.title, fontSize = 22.sp, color = Color.White, fontWeight = FontWeight.Bold)
                Text(
                    text = if (frame.isSinglePlant) "Toque na imagem para ver detalhes." else "Toque em uma folha para saber mais.",
                    fontSize = 13.sp,
                    color = Color.White
                )
            }
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            val imageResId = context.resources.getIdentifier(frame.backgroundImageRes, "drawable", context.packageName)

            if (imageResId != 0) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.8f)
                        .aspectRatio(0.75f)
                ) {

                    Image(
                        painter = painterResource(id = imageResId),
                        contentDescription = frame.title,
                        modifier = Modifier
                            .matchParentSize()
                            .clip(RoundedCornerShape(12.dp))
                            .pointerInput(frame) {
                                detectTapGestures { offset ->

                                    val xTouchPercent = offset.x / size.width
                                    val yTouchPercent = offset.y / size.height

                                    println("MAPEAMENTO OVAL -> ClickableArea(\"ID_DA_PLANTA\", ${String.format("%.2ff", xTouchPercent)}, ${String.format("%.2ff", yTouchPercent)}, 0.12f, 0.08f),")

                                    if (frame.isSinglePlant) {
                                        CerradoRepository.plants[frame.singlePlantId]?.let {
                                            onPlantSelect(it)
                                        }
                                    } else {
                                        val match = frame.clickableAreas.firstOrNull { area ->
                                            // Calcula a distância relativa baseada nos eixos X e Y da elipse
                                            val dx = (xTouchPercent - area.xPercent) / area.widthPercent
                                            val dy = (yTouchPercent - area.yPercent) / area.heightPercent

                                            // Se a soma dos quadrados for menor ou igual a 1, o toque foi dentro da oval
                                            (dx.pow(2) + dy.pow(2)) <= 1f
                                        }

                                        match?.let { area ->
                                            CerradoRepository.plants[area.plantId]?.let {
                                                onPlantSelect(it)
                                            }
                                        }
                                    }
                                }
                            },
                        contentScale = ContentScale.Fit
                    )

                    Canvas(
                        modifier = Modifier.matchParentSize()
                    ) {
                        frame.clickableAreas.forEach { area ->
                            // Converte as porcentagens para os pixels reais da tela
                            val centroX = size.width * area.xPercent
                            val centroY = size.height * area.yPercent
                            val raioX = size.width * area.widthPercent
                            val raioY = size.height * area.heightPercent

                            drawOval(
                                color = Color.Red,
                                topLeft = Offset(centroX - raioX, centroY - raioY),
                                size = androidx.compose.ui.geometry.Size(raioX * 2, raioY * 2),
                                style = Stroke(width = 4.dp.toPx())
                            )
                        }
                    }
                }
            }
        }
    }
}

// 3. DIALOG DO MODAL DA PLANTA
@Composable
fun PlantModal(plant: Plant, onDismiss: () -> Unit) {
    val context = LocalContext.current
    var fullscreenImage by remember { mutableStateOf<ImageSource?>(null) }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            colors = CardDefaults.cardColors(containerColor = CorFundo),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth(0.95f) // Um pouco mais largo para aproveitar melhor tablets/telas grandes
                .fillMaxHeight(0.85f)
        ) {
            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.TopEnd) {
                    TextButton(onClick = onDismiss) {
                        Text("Fechar ✕", color = CorTextoPrincipal, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    }
                }

                val mainImgId = context.resources.getIdentifier(plant.mainImage.path, "drawable", context.packageName)
                if (mainImgId != 0) {
                    Image(
                        painter = painterResource(id = mainImgId),
                        contentDescription = plant.title,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(500.dp) // AUMENTADO: Imagem principal maior e com mais destaque
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { fullscreenImage = plant.mainImage },
                        contentScale = ContentScale.Crop
                    )
                    if (plant.mainImage.credit.isNotEmpty()) {
                        Text(
                            plant.mainImage.credit,
                            fontSize = 11.sp,
                            fontStyle = FontStyle.Italic,
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.End,
                            color = Color.Gray
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                Text(plant.title, fontSize = 24.sp, color = CorHeader, fontWeight = FontWeight.Bold)
                Text(plant.scientificName, fontSize = 16.sp, color = CorDestaque, fontStyle = FontStyle.Italic)
                Spacer(modifier = Modifier.height(12.dp))
                Text(plant.description, fontSize = 15.sp, color = CorTextoPrincipal, lineHeight = 22.sp)

                if (plant.gallery.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(20.dp))
                    Text("Mais Imagens", fontSize = 16.sp, color = CorTextoPrincipal, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))

                    // Row com scroll horizontal caso tenha muitas imagens grandes na galeria
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        plant.gallery.forEach { imgSource ->
                            val galImgId = context.resources.getIdentifier(imgSource.path, "drawable", context.packageName)
                            if (galImgId != 0) {
                                Image(
                                    painter = painterResource(id = galImgId),
                                    contentDescription = "Galeria",
                                    modifier = Modifier
                                        .size(120.dp) // AUMENTADO: De 80.dp para 120.dp (fotos maiores)
                                        .clip(RoundedCornerShape(8.dp))
                                        .clickable { fullscreenImage = imgSource },
                                    contentScale = ContentScale.Crop
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    fullscreenImage?.let { imgSource ->
        FullscreenImageModal(imageSource = imgSource, onDismiss = { fullscreenImage = null })
    }
}

// 4. MODAL FULLSCREEN PARA EXPANDIR FOTOS
@Composable
fun FullscreenImageModal(imageSource: ImageSource, onDismiss: () -> Unit) {
    val context = LocalContext.current
    val imgId = context.resources.getIdentifier(imageSource.path, "drawable", context.packageName)

    var scale by remember { mutableStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero) }

    val state = rememberTransformableState { zoomChange, offsetChange, _ ->
        scale = (scale * zoomChange).coerceIn(1f, 4f)

        if (scale > 1f) {
            // Usando valores Float puros para o cálculo de pixels do Offset
            val maxOffsetX = (scale - 1f) * 200f
            val maxOffsetY = (scale - 1f) * 250f

            offset = Offset(
                x = (offset.x + offsetChange.x).coerceIn(-maxOffsetX, maxOffsetX),
                y = (offset.y + offsetChange.y).coerceIn(-maxOffsetY, maxOffsetY)
            )
        } else {
            // Se o zoom voltar para 1x, a imagem centraliza automaticamente
            offset = Offset.Zero
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = androidx.compose.ui.window.DialogProperties(
            usePlatformDefaultWidth = false
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.75f))
                .pointerInput(scale) {
                    detectTapGestures(onTap = {
                        // Só fecha no toque se o usuário não estiver navegando com zoom
                        if (scale == 1f) onDismiss()
                    })
                },
            contentAlignment = Alignment.Center
        ) {
            if (imgId != 0) {
                Image(
                    painter = painterResource(id = imgId),
                    contentDescription = "Imagem ampliada",
                    modifier = Modifier
                        .fillMaxWidth(0.85f)
                        .fillMaxHeight(0.75f)
                        .graphicsLayer(
                            scaleX = scale,
                            scaleY = scale,
                            translationX = offset.x,
                            translationY = offset.y
                        )
                        .transformable(state = state),
                    contentScale = ContentScale.Fit
                )
            }

            if (imageSource.credit.isNotEmpty() && scale == 1f) {
                Text(
                    text = imageSource.credit,
                    color = Color.White.copy(alpha = 0.9f),
                    fontSize = 13.sp,
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 32.dp)
                        .background(Color.Black.copy(alpha = 0.5f), RoundedCornerShape(4.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }
    }
}