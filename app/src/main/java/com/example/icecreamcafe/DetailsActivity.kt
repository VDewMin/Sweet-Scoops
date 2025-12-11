package com.example.icecreamcafe

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.ImageButton
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class DetailsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            setContentView(R.layout.activity_details)
            Log.d("DetailsActivity", "Layout loaded successfully")
            
            setupBackButton()
            setupOrderButton()
            setupFavoriteButton()
            setupBottomNavigation()
            
            Log.d("DetailsActivity", "All components setup successfully")
        } catch (e: Exception) {
            Log.e("DetailsActivity", "Error in onCreate: ${e.message}", e)
            Toast.makeText(this, "Error loading details screen", Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun setupBackButton() {
        val btnBack = findViewById<android.widget.ImageButton>(R.id.btnBack)
        btnBack.setOnClickListener {
            finish()
        }
    }
    
    private fun setupOrderButton() {
        val btn = findViewById<Button>(R.id.btnOrder)
        btn.setOnClickListener {
            startActivity(Intent(this, OrderActivity::class.java))
        }
    }
    
    private fun setupFavoriteButton() {
        val btnFavorite = findViewById<ImageButton>(R.id.btnFavorite)
        btnFavorite.setOnClickListener {
            // Navigate to order screen where user can add to favorites
            startActivity(Intent(this, FavoritesActivity::class.java))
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
            Log.d("DetailsActivity", "Bottom navigation setup successful")
        } catch (e: Exception) {
            Log.e("DetailsActivity", "Error setting up bottom navigation: ${e.message}", e)
        }
    }
}
