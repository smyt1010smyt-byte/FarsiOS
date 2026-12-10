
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

        window.statusBarColor = Color.rgb(20, 24, 35)
        window.navigationBarColor = Color.rgb(20, 24, 35)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 40, 32, 40)
            setBackgroundColor(Color.rgb(15, 19, 30))
        }

        fun addText(text: String, size: Float, color: Int) {
            val view = TextView(this).apply {
                this.text = text
                textSize = size
                setTextColor(color)
                gravity = Gravity.CENTER
                setPadding(12, 20, 12, 20)
            }
            root.addView(view)
        }

        addText("FarsiOS", 34f, Color.WHITE)
        addText("رابط هوشمند فارسی اندروید", 22f, Color.CYAN)
        addText("به دنیای فارسی خوش آمدید", 18f, Color.WHITE)

        addText("🌐 بررسی پشتیبانی زبان فارسی", 18f, Color.WHITE)
        addText("⌨️ ابزارهای فارسی", 18f, Color.WHITE)
        addText("⚙️ تنظیمات رابط کاربری", 18f, Color.WHITE)

        addText("نسخه آزمایشی 1.0", 14f, Color.LTGRAY)

        setContentView(root)
    }
}
