package com.example.lab4

import android.app.Activity         // 引入 Activity 類，用於 setResult 的 RESULT_OK 常量
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
// import androidx.core.os.bundleOf // 不再需要 bundleOf，因為直接用 putExtra
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SecActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sec)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // --- 最小化的優化點 1: 直接使用 val 定義 UI 元件，保持與原始程式碼相似結構 ---
        val edDrink = findViewById<TextView>(R.id.edDrink)
        val rgSugar = findViewById<RadioGroup>(R.id.rgSugar)
        val rgIce = findViewById<RadioGroup>(R.id.rgIce)
        val btnSend = findViewById<Button>(R.id.btnSend)

        btnSend.setOnClickListener {
            if (edDrink.text.isEmpty()) {
                Toast.makeText(this, "請輸入飲料名稱", Toast.LENGTH_SHORT).show()
            } else {
                // --- 最小化的優化點 2: 更健壯地獲取選中的 RadioButton 文字，防止崩潰 ---
                // 如果沒有選擇 RadioButton，checkedRadioButtonId 會是 -1，findViewById(null) 會崩潰。
                // 這裡加入安全檢查，確保即使未選中也不會崩潰，並提供一個預設值。
                val selectedSugar = if (rgSugar.checkedRadioButtonId != -1) {
                    findViewById<RadioButton>(rgSugar.checkedRadioButtonId).text.toString()
                } else {
                    "未選擇" // 提供預設值，例如 "未選擇"
                }

                val selectedIce = if (rgIce.checkedRadioButtonId != -1) {
                    findViewById<RadioButton>(rgIce.checkedRadioButtonId).text.toString()
                } else {
                    "未選擇" // 提供預設值
                }

                // --- 最小化的優化點 3: 直接在 Intent 中放入 extra，避免 Bundle 中間變數 ---
                // 使用 Intent 的 putExtra() 方法，更直接地添加數據，移除 bundleOf 的使用。
                val resultIntent = Intent().apply {
                    putExtra("drink", edDrink.text.toString())
                    putExtra("sugar", selectedSugar)
                    putExtra("ice", selectedIce)
                }

                // --- 最小化的優化點 4: 明確指定 Activity.RESULT_OK ---
                setResult(Activity.RESULT_OK, resultIntent) // 語義更清晰
                finish()
            }
        }
    }
}