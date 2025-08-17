package com.example.lesson19

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.lesson19.databinding.ActivitySecondBinding


class SecondActivity : AppCompatActivity() {

    private var binding: ActivitySecondBinding? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding?.root)

        val text = intent.getStringExtra("TEXT") ?: "Сообщение не получено"
        binding?.tvSecondActivity?.text = text

    }
}