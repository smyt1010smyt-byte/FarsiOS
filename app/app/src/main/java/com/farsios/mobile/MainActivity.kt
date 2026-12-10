
package com.farsios.mobile

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            window.statusBarColor = Color.rgb(15, 19, 30)
            window.navigationBarColor = Color.rgb(15, 19, 30)

            val root = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                setPadding(32, 40, 32, 40)
                setBackgroundColor(Color.rgb(15, 19, 30))
            }

            val title = TextView(this).apply {
                text = "FarsiOS"
                textSize = 36f
                setTextColor(Color.WHITE)
                gravity = Gravity.CENTER
            }

            val subtitle = TextView(this).apply {
                text = "رابط هوشمند فارسی اندروید"
                textSize = 22f
                setTextColor(Color.CYAN)
                gravity = Gravity.CENTER
                setPadding(10, 30, 10, 30)
            }

            root.addView(title)
            root.addView(subtitle)

            setContentView(root)

        } catch (e: Exception) {
            android.util.Log.e("FarsiOS", "Startup error", e)
            throw e
        }
    }
}
