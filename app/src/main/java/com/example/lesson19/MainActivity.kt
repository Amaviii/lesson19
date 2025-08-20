package com.example.lesson19

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportFragmentManager.beginTransaction()
            .add(R.id.fragment_container, FragmentB())
            .commit()

        val replaceButton = findViewById<Button>(R.id.replace_btn)
        replaceButton.setOnClickListener {
            replaceFragment()
        }

    }

    fun replaceFragment () {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, FragmentA())
            .addToBackStack(null)
            .commit()
    }

}