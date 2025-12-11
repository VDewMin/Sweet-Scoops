package com.example.icecreamcafe

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import com.google.android.material.bottomnavigation.BottomNavigationView

class OrderActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order)

        setupBackButton()
        setupConfirmButton()
        setupBottomNavigation()
    }
    
    private fun setupBackButton() {
        val btnBack = findViewById<android.widget.ImageButton>(R.id.btnBack)
        btnBack.setOnClickListener {
            finish()
        }
    }
    
    private fun setupConfirmButton() {
        val btn = findViewById<Button>(R.id.btnConfirm)
        btn.setOnClickListener {
            // Navigate to cart screen
            val intent = Intent(this, CartActivity::class.java)
            startActivity(intent)
            finish() // Close order activity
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
                        val intent = Intent(this, CartActivity::class.java)
                        startActivity(intent)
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
        } catch (e: Exception) {
            Log.e("OrderActivity", "Error setting up bottom navigation: ${e.message}", e)
        }
    }
}
