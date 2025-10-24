package com.app.jeet.UI.Fragments

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.app.jeet.R
import com.app.jeet.UI.CreateQuotation
import com.app.jeet.databinding.FragmentQuotationBinding

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [QuotationFrag.newInstance] factory method to
 * create an instance of this fragment.
 */
class QuotationFrag : Fragment() {

    lateinit var binding: FragmentQuotationBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding = FragmentQuotationBinding.inflate(layoutInflater)
        // Inflate the layout for this fragment

        binding.btnCreateQuotation.setOnClickListener {
            startActivity(Intent(context, CreateQuotation::class.java))
        }

        return  binding.root
    }


}