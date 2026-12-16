
package com.rootxbd.unlocktool

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val purple = Color.rgb(170, 40, 255)
    private val backgroundColor = Color.rgb(10, 8, 18)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = backgroundColor
        window.navigationBarColor = backgroundColor

        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setPadding(20, 25, 20, 20)
        root.setBackgroundColor(backgroundColor)

        val scroll = ScrollView(this)
        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL

        val title = TextView(this)
        title.text = "ROOTX BD"
        title.textSize = 32f
        title.setTextColor(Color.WHITE)
        title.typeface = Typeface.DEFAULT_BOLD
        layout.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "ANDROID UNLOCK UTILITY"
        subtitle.textSize = 12f
        subtitle.setTextColor(purple)
        layout.addView(subtitle)

        val banner = TextView(this)
        banner.text = "\n♛ ROOTX BD ♛\n\nUNLOCK YOUR PHONE'S FULL POTENTIAL\n\nXIAOMI • REDMI • POCO\n"
        banner.textSize = 19f
        banner.gravity = Gravity.CENTER
        banner.setTextColor(Color.WHITE)
        banner.setPadding(15, 35, 15, 35)

        val shape = GradientDrawable()
        shape.setColor(Color.rgb(35, 15, 55))
        shape.setCornerRadius(25f)
        shape.setStroke(2, purple)
        banner.background = shape

        val bannerParams = LinearLayout.LayoutParams(-1, -2)
        bannerParams.setMargins(0, 25, 0, 25)
        layout.addView(banner, bannerParams)

        val heading = TextView(this)
        heading.text = "DEVICE TOOLS"
        heading.textSize = 19f
        heading.setTextColor(purple)
        layout.addView(heading)

        val items = listOf(
            "🔓  Bootloader Unlock",
            "📦  Flash Fastboot ROM",
            "🛠  Mi Assistant",
            "📂  Firmware Extractor",
            "📱  Device Information",
            "⏱  Unlock Waiting Time"
        )

        for (item in items) {
            val button = TextView(this)
            button.text = item
            button.textSize = 16f
            button.setTextColor(Color.WHITE)
            button.setPadding(20, 22, 15, 22)

            val buttonShape = GradientDrawable()
            buttonShape.setColor(Color.rgb(30, 24, 42))
            buttonShape.setCornerRadius(18f)
            buttonShape.setStroke(1, purple)
            button.background = buttonShape

            button.setOnClickListener {
                Toast.makeText(
                    this,
                    "$item - Coming Soon",
                    Toast.LENGTH_SHORT
                ).show()
            }

            val params = LinearLayout.LayoutParams(-1, -2)
            params.setMargins(0, 10, 0, 5)
            layout.addView(button, params)
        }

        val footer = TextView(this)
        footer.text = "\nROOTX BD © 2026\nXIAOMI • REDMI • POCO"
        footer.gravity = Gravity.CENTER
        footer.setTextColor(Color.GRAY)
        layout.addView(footer)

        scroll.addView(layout)
        root.addView(scroll)
        setContentView(root)
    }
}
