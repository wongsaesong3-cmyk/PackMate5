package com.packmate5.app

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etBags = findViewById<EditText>(R.id.etBags)
        val etPerBag = findViewById<EditText>(R.id.etPerBag)
        val btnCalc = findViewById<Button>(R.id.btnCalc)
        val btnClear = findViewById<Button>(R.id.btnClear)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        btnCalc.setOnClickListener {
            val bagsStr = etBags.text.toString().trim()
            val perBagStr = etPerBag.text.toString().trim()

            // ล้างผลเก่าก่อนตรวจสอบทุกครั้ง
            tvResult.text = ""

            if (bagsStr.isEmpty() || perBagStr.isEmpty()) {
                tvResult.text = "กรุณากรอกข้อมูลให้ครบทั้ง 2 ช่อง"
                return@setOnClickListener
            }

            val bags = bagsStr.toIntOrNull()
            val perBag = perBagStr.toIntOrNull()

            if (bags == null || perBag == null || bags !in 1..1000 || perBag !in 1..1000) {
                tvResult.text = "กรุณากรอกจำนวนเต็มระหว่าง 1–1,000 เท่านั้น"
                return@setOnClickListener
            }

            val total = bags * perBag
            tvResult.text = "จำนวนขนมทั้งหมด: $total ชิ้น"
        }

        btnClear.setOnClickListener {
            etBags.text.clear()
            etPerBag.text.clear()
            tvResult.text = ""
        }
    }
}
