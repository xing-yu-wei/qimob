package com.weixingyu.a202305100208.qimob

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // 隐藏顶部的标题栏，让界面全屏显示，更美观
        supportActionBar?.hide()

        // 设置一个 3秒 (3000毫秒) 的倒计时
        Handler(Looper.getMainLooper()).postDelayed({
            // 倒计时结束后，跳转到主页 (MainActivity)
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)

            // 关闭启动页，这样用户按“返回键”就不会回到启动页了
            finish()
        }, 3000)
    }
}