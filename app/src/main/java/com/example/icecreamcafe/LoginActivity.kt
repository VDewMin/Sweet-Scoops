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

class LoginActivity : AppCompatActivity() {
    companion object {
        private const val TAG = "LoginActivity"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            setContentView(R.layout.activity_login)
            setupActions()
        } catch (e: Exception) {
            Log.e(TAG, "Error in onCreate: ${e.message}", e)
            Toast.makeText(this, "Error loading login screen", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupActions() {
        findViewById<Button>(R.id.btnLogin)?.setOnClickListener {
            // TODO: add real auth later
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }
        val tv = findViewById<TextView>(R.id.tvGoToSignup)
        tv?.let { textView ->
            val fullText = "Don't have an account? Sign up"
            val spannable = SpannableString(fullText)
            val start = fullText.indexOf("Sign up")
            if (start >= 0) {
                val end = start + "Sign up".length
                val clickable = object : ClickableSpan() {
                    override fun onClick(widget: View) {
                        startActivity(Intent(this@LoginActivity, SignupActivity::class.java))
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
