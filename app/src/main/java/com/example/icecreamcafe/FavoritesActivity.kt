package com.example.icecreamcafe

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class FavoritesActivity : AppCompatActivity() {
    
    companion object {
        private const val TAG = "FavoritesActivity"
    }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            setContentView(R.layout.activity_favorites)
            setupBackButton()
            setupBottomNavigation()
            Log.d(TAG, "FavoritesActivity created successfully")
        } catch (e: Exception) {
            Log.e(TAG, "Error in onCreate: ${e.message}", e)
            Toast.makeText(this, "Error loading favorites screen", Toast.LENGTH_SHORT).show()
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
                        // Already on favorites screen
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
            // Set the favorites item as selected
            bottomNavigation.selectedItemId = R.id.navigation_favorites
            Log.d(TAG, "Bottom navigation setup successful")
        } catch (e: Exception) {
            Log.e(TAG, "Error setting up bottom navigation: ${e.message}", e)
        }
    }
}





