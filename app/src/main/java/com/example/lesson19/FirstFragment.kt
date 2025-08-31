package com.example.lesson19

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.navigation.fragment.findNavController
import com.example.lesson19.SecondFragment.Companion.MESSAGE_KEY

class FirstFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_first, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<Button>(R.id.btnFirstFragment)
            .setOnClickListener {
                findNavController().navigate(R.id.action_from_firstFragment_to_secondFragment)
            }
        listenFragmentResult(view)
    }

    private fun listenFragmentResult(view: View) {
        parentFragmentManager.setFragmentResultListener(
            "key",
            this,
        ) {requestKey, bundle ->
            val result = bundle.getString(MESSAGE_KEY)
            Log.d("FragmentResult", "Received result: $result")
            view.findViewById<TextView>(R.id.tvFirstFragment).text = result
        }
    }
}