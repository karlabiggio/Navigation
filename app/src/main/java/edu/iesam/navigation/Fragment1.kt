package edu.iesam.navigation

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.navigation.fragment.findNavController

class Fragment1 : Fragment() {

    @SuppressLint("MissingInflatedId")
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val vista = inflater.inflate(R.layout.fragment_1, container, false)
        val button = vista.findViewById<Button>(R.id.button3)

        button.setOnClickListener {
            findNavController().navigate(Fragment1Directions.actionFragment1ToFragment2(usuario = "usuario"))
        }

        return vista
    }

}