package com.example.icecreamcafe

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.text.Spannable
import android.text.SpannableString
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.text.style.ForegroundColorSpan
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SignupActivity : AppCompatActivity() {
    companion object {
        private const val TAG = "SignupActivity"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            setContentView(R.layout.activity_signup)
            setupActions()
        } catch (e: Exception) {
            Log.e(TAG, "Error in onCreate: ${e.message}", e)
            Toast.makeText(this, "Error loading signup screen", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupActions() {
        findViewById<Button>(R.id.btnSignup)?.setOnClickListener {
            // After signup, go to login
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
        val tv = findViewById<TextView>(R.id.tvGoToLogin)
        tv?.let { textView ->
            val fullText = "Already have an account? Login"
            val spannable = SpannableString(fullText)
            val start = fullText.indexOf("Login")
            if (start >= 0) {
                val end = start + "Login".length
                val clickable = object : ClickableSpan() {
                    override fun onClick(widget: View) {
                        finish() // go back to login
                    }
                }
                spannable.setSpan(clickable, start, end, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
                spannable.setSpan(
                    ForegroundColorSpan(getColor(R.color.primaryColor)),
                    start,
                    end,
                    Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
                )
            }
            textView.text = spannable
            textView.movementMethod = LinkMovementMethod.getInstance()
        }
    }
}
