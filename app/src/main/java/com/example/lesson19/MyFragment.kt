package com.example.lesson19

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView

class MyFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view =  inflater.inflate(R.layout.fragment_my, container, false)

        val data = arguments?.getString("KEY_DATA", "Нет данных")

        val textView = view.findViewById<TextView>(R.id.text_view)
        textView.text = data

        return view
    }

}