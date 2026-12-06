package com.chessassist

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var voz: VozXadrez

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        voz = VozXadrez(this)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 30, 30, 30)
        }

        val titulo = TextView(this).apply {
            text = "CHESS ASSIST"
            textSize = 28f
            gravity = Gravity.CENTER
        }

        val descricao = TextView(this).apply {
            text = "Assistente de xadrez em português"
            textSize = 18f
            gravity = Gravity.CENTER
        }

        val botao = Button(this).apply {
            text = "Testar voz"

            setOnClickListener {
                voz.falar(
                    "Chess Assist iniciado. " +
                    "Teste de voz em português."
                )
            }
        }

        layout.addView(titulo)
        layout.addView(descricao)
        layout.addView(botao)

        setContentView(layout)
    }

    override fun onDestroy() {
        voz.fechar()
        super.onDestroy()
    }
}
