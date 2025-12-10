package com.cookandroid.selfproject4_4

import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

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

        val switchStart: Switch = findViewById(R.id.switchStart)
        val radioGroup: RadioGroup = findViewById(R.id.radioGroup)
        val rdoOreo: RadioButton = findViewById(R.id.rdoOreo)
        val rdoPie: RadioButton = findViewById(R.id.rdoPie)
        val rdoQ: RadioButton = findViewById(R.id.rdoQ)
        val imgResult: ImageView = findViewById(R.id.imgResult)
        val btnExit: Button = findViewById(R.id.btnExit)
        val btnInit: Button = findViewById(R.id.btnInit)

        radioGroup.isEnabled = false

        // 스위치 ON 시 라디오 활성화
        switchStart.setOnCheckedChangeListener { _, isChecked ->
            radioGroup.isEnabled = isChecked
            if (!isChecked) {
                radioGroup.clearCheck()
                imgResult.setImageResource(R.drawable.andro_default)
            }
        }

        // 라디오 선택시 이미지 즉시 변경
        rdoOreo.setOnClickListener { imgResult.setImageResource(R.drawable.oreo) }
        rdoPie.setOnClickListener { imgResult.setImageResource(R.drawable.pie) }
        rdoQ.setOnClickListener { imgResult.setImageResource(R.drawable.q) }

        // 종료 버튼
        btnExit.setOnClickListener { finishAffinity() }

        // 처음으로(초기화)
        btnInit.setOnClickListener {
            switchStart.isChecked = false
            radioGroup.clearCheck()
            imgResult.setImageResource(R.drawable.andro_default)
            Toast.makeText(this, "초기화 완료", Toast.LENGTH_SHORT).show()
        }
    }
}
