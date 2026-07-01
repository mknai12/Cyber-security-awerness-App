package com.example.ui

import android.media.AudioFormat
import android.media.AudioManager
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlin.math.sin

object CyberSoundEffects {
    private val scope = CoroutineScope(Dispatchers.Default)

    fun playClick() {
        if (!com.example.data.UserSettings.soundEffectsEnabled.value) return
        scope.launch {
            generateTone(1200, 20, 0.25f)
        }
    }

    fun playNavigation() {
        if (!com.example.data.UserSettings.soundEffectsEnabled.value) return
        scope.launch {
            generateTone(880, 40, 0.2f)
            kotlinx.coroutines.delay(40)
            generateTone(1320, 60, 0.25f)
        }
    }

    fun playScanBlip() {
        if (!com.example.data.UserSettings.soundEffectsEnabled.value) return
        scope.launch {
            generateSweep(1800, 2400, 80, 0.18f)
        }
    }

    fun playSuccess() {
        if (!com.example.data.UserSettings.soundEffectsEnabled.value) return
        scope.launch {
            // Ascending major tech chime
            generateTone(587, 80, 0.25f) // D5
            kotlinx.coroutines.delay(70)
            generateTone(740, 80, 0.25f) // F#5
            kotlinx.coroutines.delay(70)
            generateTone(880, 80, 0.25f) // A5
            kotlinx.coroutines.delay(70)
            generateSweep(1174, 1760, 180, 0.35f) // D6 -> A6
        }
    }

    fun playThreatAlert() {
        if (!com.example.data.UserSettings.soundEffectsEnabled.value) return
        scope.launch {
            // Alternating emergency pitch
            repeat(2) {
                generateSweep(680, 340, 150, 0.4f)
                kotlinx.coroutines.delay(50)
                generateSweep(340, 680, 150, 0.4f)
                kotlinx.coroutines.delay(50)
            }
        }
    }

    fun playCodeDial() {
        if (!com.example.data.UserSettings.soundEffectsEnabled.value) return
        scope.launch {
            generateTone(697, 80, 0.3f) // DTMF row 1
            generateTone(1209, 80, 0.3f) // DTMF col 1
        }
    }

    private fun generateTone(frequency: Int, durationMs: Int, volume: Float) {
        val sampleRate = 22050
        val numSamples = (sampleRate * (durationMs / 1000.0)).toInt()
        val sample = ByteArray(numSamples * 2)
        
        for (i in 0 until numSamples) {
            // Envelope to avoid pop/clicks
            val envelope = when {
                i < numSamples * 0.15 -> i / (numSamples * 0.15f)
                i > numSamples * 0.8 -> (numSamples - i) / (numSamples * 0.2f)
                else -> 1.0f
            }
            val angle = 2.0 * Math.PI * i / (sampleRate / frequency.toDouble())
            val value = (sin(angle) * 32767 * volume * envelope).toInt().toShort()
            sample[i * 2] = (value.toInt() and 0xff).toByte()
            sample[i * 2 + 1] = ((value.toInt() shr 8) and 0xff).toByte()
        }

        try {
            val audioTrack = AudioTrack(
                AudioManager.STREAM_MUSIC,
                sampleRate,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT,
                sample.size,
                AudioTrack.MODE_STATIC
            )
            audioTrack.write(sample, 0, sample.size)
            audioTrack.play()
            scope.launch {
                kotlinx.coroutines.delay(durationMs + 100L)
                audioTrack.release()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun generateSweep(startFreq: Int, endFreq: Int, durationMs: Int, volume: Float) {
        val sampleRate = 22050
        val numSamples = (sampleRate * (durationMs / 1000.0)).toInt()
        val sample = ByteArray(numSamples * 2)

        for (i in 0 until numSamples) {
            val t = i.toDouble() / sampleRate
            val tFraction = i.toDouble() / numSamples
            val currentFreq = startFreq + (endFreq - startFreq) * tFraction
            val angle = 2.0 * Math.PI * currentFreq * t
            
            val envelope = when {
                i < numSamples * 0.1 -> i / (numSamples * 0.1f)
                i > numSamples * 0.7f -> (numSamples - i) / (numSamples * 0.3f)
                else -> 1.0f
            }
            
            val value = (sin(angle) * 32767 * volume * envelope).toInt().toShort()
            sample[i * 2] = (value.toInt() and 0xff).toByte()
            sample[i * 2 + 1] = ((value.toInt() shr 8) and 0xff).toByte()
        }

        try {
            val audioTrack = AudioTrack(
                AudioManager.STREAM_MUSIC,
                sampleRate,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT,
                sample.size,
                AudioTrack.MODE_STATIC
            )
            audioTrack.write(sample, 0, sample.size)
            audioTrack.play()
            scope.launch {
                kotlinx.coroutines.delay(durationMs + 100L)
                audioTrack.release()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
