package com.example.icecreamcafe

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {
    
    companion object {
        private const val TAG = "HomeActivity"
    }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            setContentView(R.layout.activity_home)
            setupFlavorCards()
            setupBackButton()
            setupBottomNavigation()
        } catch (e: Exception) {
            Log.e(TAG, "Error in onCreate: ${e.message}", e)
            Toast.makeText(this, "Error loading home screen", Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun setupFlavorCards() {
        try {
            // Set up click listener for chocolate flavor card
            val chocolateLayout = findViewById<View>(R.id.chocolateLayout)
            if (chocolateLayout != null) {
                chocolateLayout.setOnClickListener {
                    try {
                        Log.d(TAG, "Chocolate flavor card clicked")
                        val intent = Intent(this, DetailsActivity::class.java)
                        intent.putExtra("flavor", "chocolate")
                        startActivity(intent)
                    } catch (e: Exception) {
                        Log.e(TAG, "Error starting DetailsActivity: ${e.message}", e)
                        Toast.makeText(this, "Error navigating to details", Toast.LENGTH_SHORT).show()
                    }
                }
                Log.d(TAG, "Chocolate flavor card setup successful")
            } else {
                Log.e(TAG, "chocolateLayout not found in layout")
            }
            
            // You can add more flavor cards here later
            // For now, just log that setup is complete
            Log.d(TAG, "Flavor cards setup complete")
            
        } catch (e: Exception) {
            Log.e(TAG, "Error setting up flavor cards: ${e.message}", e)
            Toast.makeText(this, "Error setting up flavor cards", Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun setupBackButton() {
        try {
            val btnBack = findViewById<android.widget.ImageButton>(R.id.btnBack)
            if (btnBack != null) {
                btnBack.setOnClickListener {
                    finish()
                }
                Log.d(TAG, "Back button setup successful")
            } else {
                Log.e(TAG, "btnBack button not found in layout")
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error setting up back button: ${e.message}", e)
        }
    }
    
    private fun setupBottomNavigation() {
        try {
            val bottomNavigation = findViewById<com.google.android.material.bottomnavigation.BottomNavigationView>(R.id.bottomNavigation)
            bottomNavigation.setOnItemSelectedListener { menuItem ->
                when (menuItem.itemId) {
                    R.id.navigation_home -> {
                        // Already on home screen
                        true
                    }
                    R.id.navigation_favorites -> {
                        val intent = Intent(this, FavoritesActivity::class.java)
                        startActivity(intent)
                        true
                    }
                    R.id.navigation_cart -> {
                        // Navigate to cart screen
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
            // Set the home item as selected
            bottomNavigation.selectedItemId = R.id.navigation_home
            Log.d(TAG, "Bottom navigation setup successful")
        } catch (e: Exception) {
            Log.e(TAG, "Error setting up bottom navigation: ${e.message}", e)
        }
    }
}
