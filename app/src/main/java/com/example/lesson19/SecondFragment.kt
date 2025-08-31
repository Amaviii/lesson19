package com.example.lesson19

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.core.os.bundleOf
import androidx.navigation.fragment.findNavController

class SecondFragment : Fragment() {

    companion object {
        const val MESSAGE_KEY: String = "MESSAGE_KEY"
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_second, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val text = "Привет от второго фрагмента"
        parentFragmentManager.setFragmentResult("key", bundleOf(MESSAGE_KEY to text))

        view.findViewById<Button>(R.id.btnSecondFragment)
            .setOnClickListener {
                findNavController().navigate(R.id.action_from_secondFragment_to_firstFragment)
            }
    }
}