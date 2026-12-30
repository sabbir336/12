
package com.dreamailab.miuiwindow

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import android.graphics.Color
import android.view.Gravity
import android.widget.*
import android.graphics.Typeface

class MainActivity : Activity() {

    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 30, 24, 24)
            setBackgroundColor(Color.rgb(18, 20, 28))
        }

        val title = TextView(this).apply {
            text = "MIUI Window Pro V2"
            textSize = 26f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
        }

        val subtitle = TextView(this).apply {
            text = "Smart Floating Window Launcher"
            textSize = 14f
            setTextColor(Color.LTGRAY)
            setPadding(0, 8, 0, 25)
        }

        status = TextView(this).apply {
            textSize = 15f
            setTextColor(Color.WHITE)
            setPadding(0, 15, 0, 20)
        }

        root.addView(title)
        root.addView(subtitle)
        root.addView(status)

        addButton(root, "Enable Floating Window Permission") {
            val intent = Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:$packageName")
            )
            startActivity(intent)
        }

        addButton(root, "Check Installed Apps") {
            showInstalledApps()
        }

        addButton(root, "Refresh Status") {
            updateStatus()
        }

        setContentView(root)
        updateStatus()
    }

    private fun addButton(
        root: LinearLayout,
        text: String,
        action: () -> Unit
    ) {
        val button = Button(this).apply {
            this.text = text
            isAllCaps = false
            setOnClickListener { action() }
        }

        root.addView(
            button,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = 12
            }
        )
    }

    private fun updateStatus() {
        status.text = if (Settings.canDrawOverlays(this)) {
            "Floating Permission: ENABLED"
        } else {
            "Floating Permission: NOT ENABLED"
        }
    }

    private fun showInstalledApps() {
        val intent = Intent(Intent.ACTION_MAIN).apply {
            addCategory(Intent.CATEGORY_LAUNCHER)
        }

        val apps = packageManager.queryIntentActivities(intent, 0)

        val names = apps.map {
            it.loadLabel(packageManager).toString()
        }.distinct().sorted()

        AlertDialog.Builder(this)
            .setTitle("Installed Launchable Apps")
            .setItems(names.toTypedArray(), null)
            .setPositiveButton("Close", null)
            .show()
    }

    override fun onResume() {
        super.onResume()
        if (::status.isInitialized) updateStatus()
    }
}
