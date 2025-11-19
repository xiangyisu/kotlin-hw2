package com.example.lab5

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2
// import com.example.lab5.R // 假設你的 R 檔案在這個套件下

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        Log.e("MainActivity","onCreate")

        // --- 最小化優化點 1: 使用 findViewById 配合安全調用 (?) 或直接初始化為 lateinit 屬性 ---
        // 這裡選擇保持在 onCreate 內部宣告，並使用 val，更符合原始程式碼的局部性。
        val viewPager2: ViewPager2 = findViewById(R.id.viewPager2)
        // Kotlin 通常會自動推斷類型，但顯式宣告類型 (ViewPage2) 增加清晰度。

        // --- 最小化優化點 2: 保持 ViewPagerAdapter 的建立與設定方式 ---
        // 沒有明顯的 Kotlin 風格優化空間，保持現有程式碼的清晰度。
        val adapter = ViewPagerAdapter(supportFragmentManager, this.lifecycle)
        viewPager2.adapter = adapter

        // --- 最小化優化點 3: 保持屬性設定方式 ---
        viewPager2.offscreenPageLimit = 1
    }

    // --- 以下生命週期方法保持不變，因為它們是標準實現，沒有優化空間 ---

    override fun onRestart() {
        super.onRestart()
        Log.e("MainActivity", "onRestart")
    }

    override fun onStart() {
        super.onStart()
        Log.e("MainActivity", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.e("MainActivity", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.e("MainActivity", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.e("MainActivity","onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.e("MainActivity","onDestroy")
    }
}