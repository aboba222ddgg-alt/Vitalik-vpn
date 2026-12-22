package com.vitalik.vpn

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*
import android.graphics.Typeface

class MainActivity : Activity() {

    private val countries = listOf(
        "🇺🇸 США", "🇨🇦 Канада", "🇲🇽 Мексика",
        "🇩🇪 Германия", "🇳🇱 Нидерланды",
        "🇫🇷 Франция", "🇬🇧 Великобритания",
        "🇵🇱 Польша", "🇫🇮 Финляндия",
        "🇸🇪 Швеция", "🇪🇸 Испания",
        "🇮🇹 Италия", "🇵🇹 Португалия",
        "🇷🇴 Румыния", "🇧🇬 Болгария",
        "🇬🇷 Греция", "🇪🇪 Эстония",
        "🇱🇺 Люксембург", "🇹🇷 Турция",
        "🇯🇵 Япония", "🇰🇷 Южная Корея",
        "🇸🇬 Сингапур", "🇮🇳 Индия",
        "🇭🇰 Гонконг", "🇰🇿 Казахстан",
        "🇮🇱 Израиль", "🇦🇪 ОАЭ",
        "🇧🇷 Бразилия", "🇨🇱 Чили",
        "🇦🇷 Аргентина", "🇨🇴 Колумбия",
        "🇦🇺 Австралия", "🇿🇦 ЮАР"
    )

    private var selectedCountry = "🇩🇪 Германия"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER_HORIZONTAL
        layout.setPadding(28, 40, 28, 28)
        layout.setBackgroundColor(Color.rgb(12, 18, 32))

        val title = TextView(this)
        title.text = "VITALIK VPN"
        title.textSize = 30f
        title.setTextColor(Color.WHITE)
        title.typeface = Typeface.DEFAULT_BOLD
        title.gravity = Gravity.CENTER
        layout.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "YOUR PRIVACY. YOUR CONTROL."
        subtitle.textSize = 12f
        subtitle.setTextColor(Color.LTGRAY)
        subtitle.gravity = Gravity.CENTER
        layout.addView(subtitle)

        val status = TextView(this)
        status.text = "\n● VPN ОТКЛЮЧЁН\n"
        status.textSize = 22f
        status.setTextColor(Color.rgb(255, 100, 100))
        status.gravity = Gravity.CENTER
        layout.addView(status)

        val countryTitle = TextView(this)
        countryTitle.text = "\nВыберите страну"
        countryTitle.textSize = 18f
        countryTitle.setTextColor(Color.WHITE)
        layout.addView(countryTitle)

        val spinner = Spinner(this)
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            countries
        )
        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )
        spinner.adapter = adapter

        spinner.onItemSelectedListener =
            object : android.widget.AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: android.widget.AdapterView<*>,
                    view: android.view.View?,
                    position: Int,
                    id: Long
                ) {
                    selectedCountry = countries[position]
                }

                override fun onNothingSelected(
                    parent: android.widget.AdapterView<*>
                ) {}
            }

        layout.addView(spinner)

        val connect = Button(this)
        connect.text = "ПОДКЛЮЧИТЬСЯ"
        connect.textSize = 18f
        connect.setOnClickListener {
            Toast.makeText(
                this,
                "Сервер ещё не настроен",
                Toast.LENGTH_LONG
            ).show()
        }

        layout.addView(connect)

        val info = TextView(this)
        info.text = "\nПротокол: WireGuard\nЛокаций: 33\nIP: Не подключён"
        info.textSize = 15f
        info.setTextColor(Color.LTGRAY)
        layout.addView(info)

        setContentView(layout)
    }
}
