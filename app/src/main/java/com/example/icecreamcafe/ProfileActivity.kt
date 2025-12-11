package com.example.icecreamcafe

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.util.Log
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.imageview.ShapeableImageView

class ProfileActivity : AppCompatActivity() {
    
    companion object {
        private const val TAG = "ProfileActivity"
        private const val REQUEST_IMAGE_CAPTURE = 1
        private const val REQUEST_IMAGE_PICK = 2
        private const val PERMISSION_REQUEST_CODE = 100
    }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            setContentView(R.layout.activity_profile)
            setupBackButton()
           // setupProfilePicture()
            setupBottomNavigation()
            Log.d(TAG, "ProfileActivity created successfully")
        } catch (e: Exception) {
            Log.e(TAG, "Error in onCreate: ${e.message}", e)
            Toast.makeText(this, "Error loading profile screen", Toast.LENGTH_SHORT).show()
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
            if (bottomNavigation != null) {
                Log.d(TAG, "Bottom navigation found successfully")
                
                bottomNavigation.setOnItemSelectedListener { menuItem ->
                    Log.d(TAG, "Navigation item selected: ${menuItem.title}")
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
                            Log.d(TAG, "Profile item selected - already on profile screen")
                            true
                        }
                        else -> {
                            Log.d(TAG, "Unknown navigation item selected: ${menuItem.itemId}")
                            false
                        }
                    }
                }
                
                // Set the profile item as selected
                bottomNavigation.selectedItemId = R.id.navigation_profile
                Log.d(TAG, "Profile item set as selected")
                
                // Log all menu items to debug
                val menu = bottomNavigation.menu
                for (i in 0 until menu.size()) {
                    val item = menu.getItem(i)
                    Log.d(TAG, "Menu item ${i}: ${item.title} (ID: ${item.itemId})")
                }
                
            } else {
                Log.e(TAG, "Bottom navigation view not found")
            }
            Log.d(TAG, "Bottom navigation setup successful")
        } catch (e: Exception) {
            Log.e(TAG, "Error setting up bottom navigation: ${e.message}", e)
        }
    }
}
