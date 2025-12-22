package com.weixingyu.a202305100208.qimob

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AddActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add)

        // 1. 设置顶部标题栏的返回按钮
        val toolbar = findViewById<Toolbar>(R.id.toolbar_add)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true) // 显示左上角的返回箭头
        toolbar.setNavigationOnClickListener {
            finish() // 点击箭头关闭当前页面
        }

        // 2. 找到输入框和按钮
        val etTitle = findViewById<EditText>(R.id.et_title)
        val etContent = findViewById<EditText>(R.id.et_content)
        val rgMood = findViewById<RadioGroup>(R.id.rg_mood)
        val btnSave = findViewById<Button>(R.id.btn_save)

        // 3. 点击保存按钮的逻辑
        btnSave.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val content = etContent.text.toString().trim()

            // 简单的防空判断
            if (title.isEmpty()) {
                Toast.makeText(this, "请输入标题", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (content.isEmpty()) {
                Toast.makeText(this, "请输入日记内容", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 获取选中的心情 (0=开心, 1=平淡, 2=难过)
            val mood = when (rgMood.checkedRadioButtonId) {
                R.id.rb_happy -> 0
                R.id.rb_sad -> 2
                else -> 1 // 默认为平淡
            }

            // 获取当前时间 (格式：2023-12-22 10:30)
            val date = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Date())

            // 4. 创建日记对象
            val diary = Diary(
                title = title,
                content = content,
                date = date,
                mood = mood
            )

            // 5. 存入数据库 (一行代码搞定！)
            AppDatabase.getDatabase(this).diaryDao().insert(diary)

            // 6. 提示成功并关闭页面
            Toast.makeText(this, "保存成功！", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}