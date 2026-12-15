package com.draxon.client

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {
    private val purple = Color.rgb(174, 91, 255)
    private val dark = Color.rgb(15, 12, 22)
    private val toggles = listOf(
        "Prisa minera" to "Efecto disponible mediante comandos del mundo",
        "Resistencia al fuego" to "Protección frente al fuego",
        "Resistencia" to "Efecto defensivo",
        "Regeneración" to "Efecto de recuperación",
        "Visión nocturna" to "Mejora la visibilidad en zonas oscuras",
        "Armadura / tótems" to "Guía: gestión manual dentro del inventario",
        "X-Ray" to "Guía: paquete de recursos permitido por el mundo"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = dark
        window.navigationBarColor = dark

        val scroll = ScrollView(this).apply { setBackgroundColor(dark) }
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 28, 22, 28)
        }
        scroll.addView(page)

        val title = TextView(this).apply {
            text = "DRAXON CLIENT"
            textSize = 28f
            setTextColor(Color.WHITE)
            typeface = Typeface.create("sans-serif-black", Typeface.BOLD)
            gravity = Gravity.CENTER
        }
        page.addView(title)
        page.addView(label("BEDROCK COMPANION  •  ANDROID", 11f, purple, true))
        page.addView(space(22))

        val info = TextView(this).apply {
            text = "PANEL DE UTILIDADES"
            textSize = 14f
            setTextColor(purple)
            typeface = Typeface.DEFAULT_BOLD
        }
        page.addView(info)
        page.addView(space(10))

        toggles.forEach { (name, description) ->
            val card = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(16, 12, 16, 12)
                setBackgroundColor(Color.rgb(31, 24, 43))
            }
            val row = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
            }
            val text = TextView(this).apply {
                this.text = name
                textSize = 16f
                setTextColor(Color.WHITE)
                typeface = Typeface.DEFAULT_BOLD
            }
            row.addView(text, LinearLayout.LayoutParams(0, -2, 1f))
            val button = Switch(this).apply {
                text = ""
                buttonTintList = android.content.res.ColorStateList.valueOf(purple)
                setOnCheckedChangeListener { _, checked ->
                    Toast.makeText(this@MainActivity,
                        if (checked) "$name: guía activada" else "$name: guía desactivada",
                        Toast.LENGTH_SHORT).show()
                }
            }
            row.addView(button)
            card.addView(row)
            val sub = TextView(this).apply {
                this.text = description
                textSize = 12f
                setTextColor(Color.LTGRAY)
            }
            card.addView(sub)
            val params = LinearLayout.LayoutParams(-1, -2)
            params.bottomMargin = 10
            page.addView(card, params)
        }

        val note = TextView(this).apply {
            text = "Nota: esta app es un panel complementario. Los interruptores son controles visuales; no modifican Minecraft ni automatizan acciones dentro del juego."
            textSize = 12f
            setTextColor(Color.LTGRAY)
            setPadding(4, 18, 4, 8)
        }
        page.addView(note)
        setContentView(scroll)
    }

    private fun label(s: String, size: Float, color: Int, bold: Boolean) =
        TextView(this).apply {
            text = s; textSize = size; setTextColor(color)
            gravity = Gravity.CENTER
            if (bold) typeface = Typeface.DEFAULT_BOLD
        }

    private fun space(h: Int) = View(this).apply {
        layoutParams = LinearLayout.LayoutParams(1, h)
    }
}
