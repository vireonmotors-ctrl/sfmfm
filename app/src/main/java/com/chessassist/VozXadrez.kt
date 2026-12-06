package com.chessassist

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

class VozXadrez(context: Context) {

    private var tts: TextToSpeech? = null
    private var pronto = false

    init {
        tts = TextToSpeech(
            context.applicationContext
        ) { status ->

            if (status == TextToSpeech.SUCCESS) {

                val resultado = tts?.setLanguage(
                    Locale("pt", "BR")
                )

                pronto =
                    resultado != TextToSpeech.LANG_MISSING_DATA &&
                    resultado != TextToSpeech.LANG_NOT_SUPPORTED
            }
        }
    }

    fun falar(texto: String) {
        if (pronto) {
            tts?.speak(
                texto,
                TextToSpeech.QUEUE_FLUSH,
                null,
                "chess-assist"
            )
        }
    }

    fun falarJogada(
        peca: String,
        origem: String,
        destino: String
    ) {
        falar(
            "Melhor jogada: $peca " +
            "de ${pronunciar(origem)} " +
            "para ${pronunciar(destino)}."
        )
    }

    private fun pronunciar(casa: String): String {

        val letra = when (casa[0]) {
            'a' -> "á"
            'b' -> "bê"
            'c' -> "cê"
            'd' -> "dê"
            'e' -> "é"
            'f' -> "efe"
            'g' -> "gê"
            'h' -> "agá"
            else -> casa[0].toString()
        }

        return "$letra ${casa[1]}"
    }

    fun fechar() {
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
