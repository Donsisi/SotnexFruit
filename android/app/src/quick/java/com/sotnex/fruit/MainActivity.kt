package com.sotnex.fruit

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {
    private var count = 0
    private var total = 0L
    private lateinit var countText: TextView
    private lateinit var totalText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(24,105,75)
        window.decorView.layoutDirection = View.LAYOUT_DIRECTION_RTL

        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22,28,22,24)
            setBackgroundColor(Color.rgb(247,250,247))
        }

        val scroll = ScrollView(this)
        scroll.addView(page)
        setContentView(scroll)

        page.addView(text("SOTNEX FRUIT",14,Color.rgb(24,105,75),true))
        page.addView(text("مدیریت فروش میوه",27,Color.rgb(30,55,40),true))
        page.addView(text("داشبورد فروشگاه شما",15,Color.GRAY,false))

        page.addView(text("خلاصه امروز",21,Color.DKGRAY,true).apply {
            setPadding(0,32,0,12)
        })

        totalText = text("۰ تومان",22,Color.rgb(24,105,75),true)
        countText = text("۰ فروش",18,Color.DKGRAY,true)

        card(page,"مجموع فروش",totalText)
        card(page,"تعداد فروش",countText)

        page.addView(text("دسترسی سریع",21,Color.DKGRAY,true).apply {
            setPadding(0,28,0,12)
        })

        action(page,"🍎   ثبت فروش آزمایشی") {
            count++
            total += 125000
            countText.text = digits("$count فروش")
            totalText.text = digits("%,d تومان".format(total))
            Toast.makeText(this,"فروش ثبت شد",Toast.LENGTH_SHORT).show()
        }

        action(page,"🧺   مدیریت خرید") {
            Toast.makeText(this,"بخش خرید در نسخه بعدی تکمیل می‌شود",Toast.LENGTH_SHORT).show()
        }

        action(page,"📊   گزارش‌ها و تحلیل") {
            Toast.makeText(this,"گزارش‌ها در نسخه بعدی تکمیل می‌شوند",Toast.LENGTH_SHORT).show()
        }

        action(page,"⚙️   تنظیمات") {
            Toast.makeText(this,"SotnexFruit نسخه 1.0.0",Toast.LENGTH_SHORT).show()
        }
    }

    private fun card(parent: LinearLayout,title: String,value: TextView) {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20,18,20,18)
            setBackgroundColor(Color.WHITE)
        }
        box.addView(text(title,14,Color.GRAY,false))
        box.addView(value)
        parent.addView(box,params(-1,-2))
    }

    private fun action(parent: LinearLayout,title: String,run: () -> Unit) {
        val b = Button(this).apply {
            text = title
            textSize = 16f
            isAllCaps = false
            setOnClickListener { run() }
        }
        parent.addView(b,params(-1,-2))
    }

    private fun text(s:String,size:Int,color:Int,bold:Boolean) =
        TextView(this).apply {
            text = s
            textSize = size.toFloat()
            setTextColor(color)
            gravity = Gravity.RIGHT or Gravity.CENTER_VERTICAL
            if(bold) setTypeface(null,1)
            setPadding(0,8,0,8)
        }

    private fun digits(s:String) =
        s.map { if(it in '0'..'9') ('۰'.code + it-'0').toChar() else it }.joinToString("")

    private fun params(w:Int,h:Int) =
        LinearLayout.LayoutParams(w,h).apply { bottomMargin = 12 }
}
