package com.youssef.royaleai

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 28, 28, 28)
        }
        root.addView(TextView(this).apply {
            text = "Youssef Royale AI\nنسخة تجريبية 0.2"
            textSize = 24f; gravity = Gravity.CENTER
        })
        root.addView(TextView(this).apply {
            text = "هذه النسخة تختبر النافذة الشفافة فقط. تحليل المعركة والاتصال بالذكاء الاصطناعي لم يُضافا بعد."
            textSize = 16f; gravity = Gravity.CENTER; setPadding(0, 20, 0, 20)
        })
        root.addView(Button(this).apply {
            text = "السماح بالظهور فوق التطبيقات"
            setOnClickListener {
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")))
                } else startService(Intent(this@MainActivity, OverlayService::class.java))
            }
        })
        root.addView(Button(this).apply {
            text = "عرض علامة تجريبية"
            setOnClickListener {
                if (Settings.canDrawOverlays(this@MainActivity))
                    startService(Intent(this@MainActivity, OverlayService::class.java))
            }
        })
        root.addView(Button(this).apply {
            text = "إيقاف العلامة"
            setOnClickListener { stopService(Intent(this@MainActivity, OverlayService::class.java)) }
        })
        setContentView(root)
    }
}
