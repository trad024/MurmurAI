package com.moataz.chat.murmurai

import ai.liquid.leap.ModelRunner
import ai.liquid.leap.downloader.LeapModelDownloader
import android.content.Context
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

object LeapManager {
    private val scope = CoroutineScope(Dispatchers.IO + SupervisorJob())

    private var modelRunner: ModelRunner? = null

    private val _isModelLoaded = MutableStateFlow(false)
    val isModelLoaded = _isModelLoaded.asStateFlow()

    private val _loadingProgress = MutableStateFlow(0f)
    val loadingProgress = _loadingProgress.asStateFlow()

    fun loadModel(context: Context) {
        scope.launch {
            try {
                val downloader = LeapModelDownloader(context)

                // This is the official way to load the real model
                modelRunner = downloader.loadModel(
                    modelName = "LFM2.5-Audio-1.5B",
                    quantizationType = "Q5_K_M"
                )

                _isModelLoaded.value = true
                _loadingProgress.value = 1f
                println("✅ Real LFM2.5-Audio-1.5B model loaded successfully on device!")

            } catch (e: Exception) {
                e.printStackTrace()
                println("❌ Real model loading failed: ${e.message}")
            }
        }
    }
}