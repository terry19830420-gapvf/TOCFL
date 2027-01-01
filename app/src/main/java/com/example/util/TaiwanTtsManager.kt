package com.example.util

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import java.util.UUID

class TaiwanTtsManager(context: Context) : TextToSpeech.OnInitListener {

    private var tts: TextToSpeech? = TextToSpeech(context.applicationContext, this)
    private var currentRate: Float = 0.9f
    private var activeFinalUtteranceId: String? = null

    private val _isReady = MutableStateFlow(false)
    val isReady: StateFlow<Boolean> = _isReady.asStateFlow()

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _speakingKey = MutableStateFlow<String?>(null)
    val speakingKey: StateFlow<String?> = _speakingKey.asStateFlow()

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val engine = tts ?: return
            val taiwanResult = engine.setLanguage(Locale.TAIWAN)
            if (taiwanResult == TextToSpeech.LANG_MISSING_DATA || taiwanResult == TextToSpeech.LANG_NOT_SUPPORTED) {
                val tcResult = engine.setLanguage(Locale.TRADITIONAL_CHINESE)
                if (tcResult == TextToSpeech.LANG_MISSING_DATA || tcResult == TextToSpeech.LANG_NOT_SUPPORTED) {
                    engine.setLanguage(Locale.CHINESE)
                }
            }
            engine.setSpeechRate(currentRate)
            engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                override fun onStart(utteranceId: String?) {
                    _isSpeaking.value = true
                }

                override fun onDone(utteranceId: String?) {
                    if (utteranceId == null || utteranceId == activeFinalUtteranceId) {
                        _isSpeaking.value = false
                        _speakingKey.value = null
                    }
                }

                @Deprecated("Deprecated in Java")
                override fun onError(utteranceId: String?) {
                    _isSpeaking.value = false
                    _speakingKey.value = null
                }

                override fun onError(utteranceId: String?, errorCode: Int) {
                    _isSpeaking.value = false
                    _speakingKey.value = null
                }
            })
            _isReady.value = true
        }
    }

    fun speak(text: String, rate: Float = currentRate, key: String? = null) {
        val engine = tts ?: return
        if (!_isReady.value || text.isBlank()) return
        currentRate = rate.coerceIn(0.6f, 1.3f)
        engine.setSpeechRate(currentRate)
        engine.setPitch(1.0f)
        val uttId = "tocfl_${UUID.randomUUID()}"
        activeFinalUtteranceId = uttId
        _speakingKey.value = key
        _isSpeaking.value = true
        engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, uttId)
    }

    /**
     * Reads multi-line dialogues or multi-paragraph passages with natural pauses between turns.
     * Dynamically adjusts pitch for speaker labels so blind listeners can distinguish dialogue turns.
     */
    fun speakSegmented(script: String, rate: Float = currentRate, key: String? = null) {
        val engine = tts ?: return
        if (!_isReady.value || script.isBlank()) return
        currentRate = rate.coerceIn(0.6f, 1.3f)
        engine.setSpeechRate(currentRate)

        val speakerPitchMap = mutableMapOf<String, Float>()
        val labelRegex = Regex("^([^：:]{1,6})[：:]")

        val parsed = script
            .lines()
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .map { line ->
                val match = labelRegex.find(line)
                if (match != null) {
                    val label = match.groupValues[1].trim()
                    val text = line.removeRange(match.range).trim().ifEmpty { line }
                    val pitch = speakerPitchMap.getOrPut(label) {
                        when {
                            label in listOf("男", "先生", "爸", "爸爸", "房東", "店長", "醫生", "學者甲", "甲", "主持") -> 0.85f
                            label in listOf("女", "小姐", "媽", "媽媽", "護理師", "客人", "房客", "學者乙", "乙", "來賓") -> 1.16f
                            speakerPitchMap.size % 2 == 0 -> 0.88f
                            else -> 1.14f
                        }
                    }
                    pitch to text
                } else {
                    1.0f to line
                }
            }

        if (parsed.isEmpty()) return

        engine.stop()
        _speakingKey.value = key
        _isSpeaking.value = true

        val batchId = UUID.randomUUID().toString()
        parsed.forEachIndexed { index, (pitch, seg) ->
            val mode = if (index == 0) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD
            val segId = "seg_${batchId}_$index"
            if (index == parsed.lastIndex) {
                activeFinalUtteranceId = segId
            }
            engine.setPitch(pitch)
            engine.speak(seg, mode, null, segId)
            if (index < parsed.lastIndex) {
                engine.playSilentUtterance(520L, TextToSpeech.QUEUE_ADD, "sil_${batchId}_$index")
            }
        }
    }

    fun stop() {
        tts?.stop()
        activeFinalUtteranceId = null
        _isSpeaking.value = false
        _speakingKey.value = null
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
        activeFinalUtteranceId = null
        _isReady.value = false
        _isSpeaking.value = false
        _speakingKey.value = null
    }
}

