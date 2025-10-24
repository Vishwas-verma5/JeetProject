package com.app.jeet.UI

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import com.app.jeet.R
import com.app.jeet.UI.Fragments.HomeFragment
import com.app.jeet.UI.Fragments.ProfileFrag
import com.app.jeet.UI.Fragments.QuotationFrag
import com.app.jeet.databinding.ActivityNavHomeBinding
import kotlin.text.replace

class NavHome : AppCompatActivity() {

    lateinit var binding: ActivityNavHomeBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityNavHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }




        // Default fragment
        loadFragment(HomeFragment())

        // Clicks
        binding.bottomNav.navHome .setOnClickListener {
            loadFragment(HomeFragment())
        }

        binding.bottomNav.navQuotation.setOnClickListener {
            loadFragment(QuotationFrag())
        }

//        binding.bottomNav.navProducts.setOnClickListener {
//            loadFragment(ProductsFragment())
//        }

//        binding.bottomNav.navBilling.setOnClickListener {
//            loadFragment(BillingFragment())
//        }

        binding.bottomNav.navProfile.setOnClickListener {
            loadFragment(ProfileFrag())
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.frameContainer, fragment)
            .commit()
    }



    }




