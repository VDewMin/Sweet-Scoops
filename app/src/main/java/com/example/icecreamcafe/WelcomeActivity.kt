package com.example.icecreamcafe

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {
    
    companion object {
        private const val TAG = "WelcomeActivity"
    }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            setContentView(R.layout.activity_welcome)
            setupGetStartedButton()
        } catch (e: Exception) {
            Log.e(TAG, "Error in onCreate: ${e.message}", e)
            Toast.makeText(this, "Error loading welcome screen", Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun setupGetStartedButton() {
        try {
            val btnGetStarted = findViewById<Button>(R.id.btnGetStarted)
            if (btnGetStarted != null) {
                btnGetStarted.setOnClickListener {
                    try {
                        Log.d(TAG, "Get Started button clicked")
                        val intent = Intent(this, OnboardingActivity::class.java)
                        startActivity(intent)
                        finish() // Close welcome activity
                    } catch (e: Exception) {
                        Log.e(TAG, "Error starting HomeActivity: ${e.message}", e)
                        Toast.makeText(this, "Error navigating to home", Toast.LENGTH_SHORT).show()
                    }
                }
                Log.d(TAG, "Get Started button setup successful")
            } else {
                Log.e(TAG, "btnGetStarted button not found in layout")
                Toast.makeText(this, "Button not found", Toast.LENGTH_SHORT).show()
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error setting up button: ${e.message}", e)
            Toast.makeText(this, "Error setting up button", Toast.LENGTH_SHORT).show()
        }
    }
    

}
