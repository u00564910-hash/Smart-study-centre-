package com.smartstudycenter.app.ui

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.pdf.PdfRenderer
import android.net.Uri
import android.os.ParcelFileDescriptor
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.smartstudycenter.app.model.Chapter
import com.smartstudycenter.app.ui.theme.RoyalBlue
import com.smartstudycenter.app.ui.theme.RoyalBlueDark
import java.io.File
import java.io.FileOutputStream

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun PdfViewerScreen(chapter: Chapter) {
    val context = LocalContext.current

    // Check if an offline PDF is bundled in assets/pdfs/...
    val localBitmaps = remember(chapter) {
        val assetPath = chapter.localPdfAsset ?: return@remember null
        try {
            val tempFile = File(context.cacheDir, "temp_chapter_${chapter.number}.pdf")
            context.assets.open(assetPath).use { input ->
                FileOutputStream(tempFile).use { output -> input.copyTo(output) }
            }
            renderPdfPages(tempFile)
        } catch (_: Exception) {
            null
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Surface(
            color = RoyalBlue.copy(alpha = 0.08f),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Textbook PDF • Ch ${chapter.number}",
                        fontWeight = FontWeight.Bold,
                        color = RoyalBlueDark,
                        fontSize = 14.sp
                    )
                    Text(
                        text = chapter.title,
                        fontSize = 12.sp,
                        color = RoyalBlue
                    )
                }
                FilledTonalButton(
                    onClick = {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(chapter.pdfUrl))
                        context.startActivity(intent)
                    }
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Open External", fontSize = 12.sp)
                }
            }
        }

        if (localBitmaps != null && localBitmaps.isNotEmpty()) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(12.dp)
            ) {
                items(localBitmaps) { bmp ->
                    Image(
                        bitmap = bmp.asImageBitmap(),
                        contentDescription = "PDF Page",
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        } else {
            var isLoading by remember { mutableStateOf(true) }
            val targetUrl = if (chapter.pdfUrl.endsWith(".pdf", ignoreCase = true)) {
                "https://docs.google.com/gview?embedded=true&url=${Uri.encode(chapter.pdfUrl)}"
            } else {
                chapter.pdfUrl
            }

            Box(modifier = Modifier.fillMaxSize()) {
                AndroidView(
                    factory = { ctx ->
                        WebView(ctx).apply {
                            settings.javaScriptEnabled = true
                            settings.builtInZoomControls = true
                            settings.displayZoomControls = false
                            webViewClient = object : WebViewClient() {
                                override fun onPageFinished(view: WebView?, url: String?) {
                                    isLoading = false
                                }
                            }
                            loadUrl(targetUrl)
                        }
                    },
                    modifier = Modifier.fillMaxSize()
                )
                if (isLoading) {
                    CircularProgressIndicator(
                        color = RoyalBlue,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
            }
        }
    }
}

private fun renderPdfPages(file: File): List<Bitmap> {
    val bitmaps = mutableListOf<Bitmap>()
    val descriptor = ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY)
    val renderer = PdfRenderer(descriptor)
    for (i in 0 until renderer.pageCount) {
        val page = renderer.openPage(i)
        val bmp = Bitmap.createBitmap(page.width * 2, page.height * 2, Bitmap.Config.ARGB_8888)
        page.render(bmp, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
        bitmaps.add(bmp)
        page.close()
    }
    renderer.close()
    descriptor.close()
    return bitmaps
}
