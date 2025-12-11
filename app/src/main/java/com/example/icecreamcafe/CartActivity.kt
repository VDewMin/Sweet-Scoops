package com.example.icecreamcafe

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class CartActivity : AppCompatActivity() {
    
    private var quantity = 2
    private lateinit var tvQuantity: TextView
    private lateinit var btnDecrease: ImageButton
    private lateinit var btnIncrease: ImageButton
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        setupBackButton()
        setupBottomNavigation()
    }

    private fun setupBackButton() {
        val btnBack = findViewById<android.widget.ImageButton>(R.id.btnBack)
        btnBack.setOnClickListener {
            finish()
        }
    }
    
    private fun setupBottomNavigation() {
        try {
            val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottomNavigation)
            bottomNavigation.setOnItemSelectedListener { menuItem ->
                when (menuItem.itemId) {
                    R.id.navigation_home -> {
                        val intent = Intent(this, HomeActivity::class.java)
                        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                        startActivity(intent)
                        finish()
                        true
                    }
                    R.id.navigation_favorites -> {
                        val intent = Intent(this, FavoritesActivity::class.java)
                        startActivity(intent)
                        true
                    }
                    R.id.navigation_cart -> {
                        // Already on cart screen
                        true
                    }
                    R.id.navigation_profile -> {
                        val intent = Intent(this, ProfileActivity::class.java)
                        startActivity(intent)
                        true
                    }
                    else -> false
                }
            }
            // Set the cart item as selected
            bottomNavigation.selectedItemId = R.id.navigation_cart
            Log.d("CartActivity", "Bottom navigation setup successful")
        } catch (e: Exception) {
            Log.e("CartActivity", "Error setting up bottom navigation: ${e.message}", e)
        }
    }
}
