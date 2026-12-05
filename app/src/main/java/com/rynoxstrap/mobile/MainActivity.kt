package com.rynoxstrap.mobile

import android.app.Activity
import android.content.pm.PackageManager
import android.graphics.Color
import android.graphics.drawable.Drawable
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    private val robloxPackage = "com.roblox.client"

    private lateinit var statusText: TextView
    private lateinit var versionText: TextView
    private lateinit var launchButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.BLACK)
            setPadding(48, 96, 48, 48)
        }

        val title = TextView(this).apply {
            text = "RynoxStrap"
            textSize = 30f
            setTextColor(Color.parseColor("#D62839"))
            gravity = Gravity.CENTER
        }
        root.addView(title)

        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(40, 40, 40, 40)
            background = roundedBox("#1A1A1A", "#8B1A24")
        }
        addWithTop(root, card, 64)

        statusText = TextView(this).apply {
            textSize = 20f
            setTextColor(Color.WHITE)
        }
        card.addView(statusText)

        versionText = TextView(this).apply {
            textSize = 16f
            setTextColor(Color.parseColor("#BBBBBB"))
            setPadding(0, 16, 0, 0)
        }
        card.addView(versionText)

        launchButton = Button(this).apply {
            text = "Launch Roblox"
            isAllCaps = false
            setTextColor(Color.WHITE)
            background = roundedBox("#D62839", "#D62839")
            setOnClickListener { launchRoblox() }
        }
        addWithTop(card, launchButton, 40)

        setContentView(root)
    }

    override fun onResume() {
        super.onResume()
        refreshStatus()
    }

    private fun refreshStatus() {
        val version = getRobloxVersion()
        if (version != null) {
            statusText.text = "Roblox: Installed"
            versionText.text = "Version: $version"
            launchButton.isEnabled = true
            launchButton.alpha = 1f
        } else {
            statusText.text = "Roblox: Not installed"
            versionText.text = "Install the official Roblox app to continue."
            launchButton.isEnabled = false
            launchButton.alpha = 0.4f
        }
    }

    private fun getRobloxVersion(): String? {
        return try {
            packageManager.getPackageInfo(robloxPackage, 0).versionName
        } catch (e: PackageManager.NameNotFoundException) {
            null
        }
    }

    private fun launchRoblox() {
        val intent = packageManager.getLaunchIntentForPackage(robloxPackage)
        if (intent != null) {
            startActivity(intent)
        } else {
            Toast.makeText(this, "Roblox could not be opened", Toast.LENGTH_SHORT).show()
        }
    }

    private fun addWithTop(parent: LinearLayout, child: View, topMargin: Int) {
        parent.addView(
            child,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { this.topMargin = topMargin }
        )
    }

    private fun roundedBox(fill: String, stroke: String): Drawable {
        return GradientDrawable().apply {
            setColor(Color.parseColor(fill))
            cornerRadius = 32f
            setStroke(3, Color.parseColor(stroke))
        }
    }
}
