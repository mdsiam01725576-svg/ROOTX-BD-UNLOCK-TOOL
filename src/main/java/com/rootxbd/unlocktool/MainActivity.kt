
package com.rootxbd.unlocktool

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val purple = Color.rgb(160, 45, 255)
    private val bg = Color.rgb(10, 8, 17)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = bg
        window.navigationBarColor = bg

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
            setPadding(20, 24, 20, 20)
        }

        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        fun text(value: String, size: Float, color: Int) =
            TextView(this).apply {
                text = value
                textSize = size
                setTextColor(color)
            }

        val header = text("ROOTX BD", 30f, Color.WHITE)
        header.typeface = Typeface.DEFAULT_BOLD
        content.addView(header)

        content.addView(
            text("ANDROID UTILITY TOOL", 12f, purple)
        )

        val banner = TextView(this).apply {
            text = "\n♛  ROOTX BD  ♛\n\nUNLOCK YOUR PHONE'S FULL POTENTIAL\n\nXIAOMI • REDMI • POCO\n"
            textSize = 19f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            background = GradientDrawable().apply {
                setColor(Color.rgb(30, 15, 48))
                cornerRadius = 24f
                setStroke(2, purple)
            }
            setPadding(12, 25, 12, 25)
        }

        val params = LinearLayout.LayoutParams(
            -1, -2
        ).apply {
            setMargins(0, 28, 0, 25)
        }
        content.addView(banner, params)

        content.addView(
            text("DEVICE TOOLS", 17f, purple)
        )

        val tools = listOf(
            "🔓  Bootloader Unlock Guide",
            "📦  Fastboot ROM Guide",
            "🛠  Mi Assistant",
            "📂  Firmware Content Extractor",
            "📱  Device Information",
            "⏱  Unlock Waiting Time"
        )

        tools.forEach { item ->
            val button = TextView(this).apply {
                text = item
                textSize = 16f
                setTextColor(Color.WHITE)
                setPadding(18, 20, 18, 20)
                background = GradientDrawable().apply {
                    setColor(Color.rgb(29, 24, 39))
                    cornerRadius = 18f
                    setStroke(1, purple)
                }
                setOnClickListener {
                    Toast.makeText(
                        this@MainActivity,
                        "$item - Coming Soon",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            val lp = LinearLayout.LayoutParams(-1, -2)
            lp.setMargins(0, 10, 0, 5)
            content.addView(button, lp)
        }

        val footer = text(
            "\nROOTX BD © 2026\nMade for Xiaomi • Redmi • POCO",
            12f,
            Color.GRAY
        )
        footer.gravity = Gravity.CENTER
        content.addView(footer)

        scroll.addView(content)
        root.addView(
            scroll,
            LinearLayout.LayoutParams(-1, 0, 1f)
        )
        setContentView(root)
    }
}
