package com.firephoenix.mouse

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.graphics.Color

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(30, 50, 30, 30)
        layout.setBackgroundColor(Color.rgb(12, 14, 16))

        val title = TextView(this)
        title.text = "FIRE PHOENIX MOUSE\nOMEGA MENU V2"
        title.textSize = 25f
        title.setTextColor(Color.GREEN)

        val info = TextView(this)
        info.text = "Autorize a sobreposição para iniciar a bolinha Ω."
        info.textSize = 16f
        info.setTextColor(Color.WHITE)

        val permission = Button(this)
        permission.text = "AUTORIZAR SOBREPOSIÇÃO"

        permission.setOnClickListener {
            val intent = Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:$packageName")
            )
            startActivity(intent)
        }

        val start = Button(this)
        start.text = "INICIAR OMEGA MENU"

        start.setOnClickListener {
            if (Settings.canDrawOverlays(this)) {
                val intent = Intent(this, BubbleService::class.java)

                if (android.os.Build.VERSION.SDK_INT >= 26) {
                    startForegroundService(intent)
                } else {
                    startService(intent)
                }

                finish()
            } else {
                permission.performClick()
            }
        }

        layout.addView(title)
        layout.addView(info)
        layout.addView(permission)
        layout.addView(start)

        setContentView(layout)
    }
}
