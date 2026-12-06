package com.chessassist

import android.app.Activity
import android.content.Intent
import android.media.projection.MediaProjectionManager
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    private val REQUEST_CAPTURE = 1001
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(32, 50, 32, 32)

        status = TextView(this)
        status.text = "Chess Assist\n\nPronto para iniciar."
        status.textSize = 20f

        val startButton = Button(this)
        startButton.text = "Iniciar captura"

        startButton.setOnClickListener {
            val manager =
                getSystemService(MEDIA_PROJECTION_SERVICE)
                    as MediaProjectionManager

            startActivityForResult(
                manager.createScreenCaptureIntent(),
                REQUEST_CAPTURE
            )
        }

        val stopButton = Button(this)
        stopButton.text = "Parar"

        stopButton.setOnClickListener {
            stopService(
                Intent(this, ScreenCaptureService::class.java)
            )

            status.text = "Captura parada."
        }

        layout.addView(status)
        layout.addView(startButton)
        layout.addView(stopButton)

        setContentView(layout)
    }

    @Deprecated("Callback necessário para autorização MediaProjection")
    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(
            requestCode,
            resultCode,
            data
        )

        if (
            requestCode == REQUEST_CAPTURE &&
            resultCode == Activity.RESULT_OK &&
            data != null
        ) {
            val serviceIntent =
                Intent(this, ScreenCaptureService::class.java)

            serviceIntent.putExtra("resultCode", resultCode)
            serviceIntent.putExtra("projectionData", data)

            startForegroundService(serviceIntent)

            status.text = "Captura iniciada."
        }
    }
}
