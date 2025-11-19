package com.example.lab4

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.lab4.R // 假設你的 R 檔案在這個套件下

class MainActivity : AppCompatActivity() {

    private lateinit var tvMeal: TextView // 宣告為 lateinit
    private lateinit var btnChoice: Button // 宣告為 lateinit

    // 使用屬性初始化 ActivityResultLauncher，使其更簡潔
    private val startForResult: ActivityResultLauncher<Intent> =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                // 使用 let 進行 null 安全處理，並直接解構 Bundle
                result.data?.extras?.let { bundle ->
                    val drink = bundle.getString("drink")
                    val sugar = bundle.getString("sugar")
                    val ice = bundle.getString("ice")
                    tvMeal.text = "飲料：$drink\n\n甜度：$sugar\n\n冰塊：$ice"
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 移除 enableEdgeToEdge 和 ViewCompat 的相關程式碼，通常在 AppCompatActivity 中不需要手動處理
        setContentView(R.layout.activity_main)

        // 使用 findViewById 找到視圖並賦值給 lateinit 屬性
        tvMeal = findViewById(R.id.tvMeal)
        btnChoice = findViewById(R.id.btnChoice)

        btnChoice.setOnClickListener {
            val intent = Intent(this, SecActivity::class.java)
            startForResult.launch(intent)
        }
    }
}