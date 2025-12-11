# 🚀 Navigation Implementation Guide

This guide shows you how to implement navigation between the 5 screens of the Ice Cream Cafe app.

## 📱 Screen Flow

```
Splash → Welcome → Home → Details → Order
```

## 🔧 Implementation Steps

### 1. Create Activity Classes

First, create the corresponding Activity classes for each screen:

```kotlin
// SplashActivity.kt
class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)
        
        // Auto-navigate to Welcome after 2 seconds
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, WelcomeActivity::class.java)
            startActivity(intent)
            finish()
        }, 2000)
    }
}
```

```kotlin
// WelcomeActivity.kt
class WelcomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)
        
        val btnGetStarted = findViewById<Button>(R.id.btnGetStarted)
        btnGetStarted.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        }
    }
}
```

```kotlin
// HomeActivity.kt
class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)
        
        // Set up click listeners for flavor cards
        val chocolateLayout = findViewById<View>(R.id.chocolateLayout)
        chocolateLayout.setOnClickListener {
            val intent = Intent(this, DetailsActivity::class.java)
            intent.putExtra("flavor", "chocolate")
            startActivity(intent)
        }
        
        // Add similar listeners for other flavors
    }
}
```

```kotlin
// DetailsActivity.kt
class DetailsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)
        
        val btnOrder = findViewById<Button>(R.id.btnOrder)
        btnOrder.setOnClickListener {
            val intent = Intent(this, OrderActivity::class.java)
            startActivity(intent)
        }
        
        // Get flavor from intent and update UI accordingly
        val flavor = intent.getStringExtra("flavor")
        updateFlavorDetails(flavor)
    }
    
    private fun updateFlavorDetails(flavor: String?) {
        // Update image, title, description based on selected flavor
        when (flavor) {
            "chocolate" -> {
                // Set chocolate flavor details
            }
            "vanilla" -> {
                // Set vanilla flavor details
            }
            "strawberry" -> {
                // Set strawberry flavor details
            }
        }
    }
}
```

```kotlin
// OrderActivity.kt
class OrderActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order)
        
        val btnConfirm = findViewById<Button>(R.id.btnConfirm)
        btnConfirm.setOnClickListener {
            // Handle order confirmation
            showOrderConfirmation()
        }
    }
    
    private fun showOrderConfirmation() {
        Toast.makeText(this, "Order placed successfully!", Toast.LENGTH_LONG).show()
        // Navigate back to home or show confirmation screen
    }
}
```

### 2. Update AndroidManifest.xml

Add all activities to your manifest:

```xml
<application
    android:allowBackup="true"
    android:icon="@mipmap/ic_launcher"
    android:label="@string/app_name"
    android:theme="@style/Theme.IceCreamCafe">
    
    <activity
        android:name=".SplashActivity"
        android:exported="true"
        android:theme="@style/Theme.AppCompat.NoActionBar">
        <intent-filter>
            <action android:name="android.intent.action.MAIN" />
            <category android:name="android.intent.category.LAUNCHER" />
        </intent-filter>
    </activity>
    
    <activity
        android:name=".WelcomeActivity"
        android:exported="false"
        android:theme="@style/Theme.AppCompat.NoActionBar" />
    
    <activity
        android:name=".HomeActivity"
        android:exported="false"
        android:theme="@style/Theme.AppCompat.NoActionBar" />
    
    <activity
        android:name=".DetailsActivity"
        android:exported="false"
        android:theme="@style/Theme.AppCompat.NoActionBar" />
    
    <activity
        android:name=".OrderActivity"
        android:exported="false"
        android:theme="@style/Theme.AppCompat.NoActionBar" />
        
</application>
```

### 3. Add Required Imports

Make sure to add these imports to your Activity files:

```kotlin
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
```

### 4. Handle Back Navigation

To handle back button presses and provide better user experience:

```kotlin
// In each Activity, override onBackPressed
override fun onBackPressed() {
    // Custom back navigation logic
    when (this) {
        is HomeActivity -> {
            // Go back to Welcome
            val intent = Intent(this, WelcomeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
        }
        is DetailsActivity -> {
            // Go back to Home
            finish()
        }
        is OrderActivity -> {
            // Go back to Details
            finish()
        }
        else -> super.onBackPressed()
    }
}
```

## 🎯 Key Features to Implement

### 1. Data Passing Between Screens
```kotlin
// Pass flavor data from Home to Details
intent.putExtra("flavor", "chocolate")
intent.putExtra("price", 4.99)
intent.putExtra("rating", 4.9)

// Receive data in Details
val flavor = intent.getStringExtra("flavor")
val price = intent.getDoubleExtra("price", 0.0)
val rating = intent.getDoubleExtra("rating", 0.0)
```

### 2. Form Validation in Order Screen
```kotlin
private fun validateForm(): Boolean {
    val name = findViewById<EditText>(R.id.etName).text.toString()
    val phone = findViewById<EditText>(R.id.etPhone).text.toString()
    val address = findViewById<EditText>(R.id.etAddress).text.toString()
    
    if (name.isEmpty() || phone.isEmpty() || address.isEmpty()) {
        Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
        return false
    }
    return true
}
```

### 3. Quantity Selection Handling
```kotlin
private fun getSelectedQuantity(): Int {
    val radioGroup = findViewById<RadioGroup>(R.id.rgQuantity)
    return when (radioGroup.checkedRadioButtonId) {
        R.id.rbQuantity1 -> 1
        R.id.rbQuantity2 -> 2
        R.id.rbQuantity3 -> 3
        else -> 1
    }
}
```

## 🚨 Common Issues and Solutions

### Issue 1: App Crashes on Button Click
**Solution**: Make sure all view IDs in your layout files match the IDs used in your Activity code.

### Issue 2: Navigation Not Working
**Solution**: Verify that all activities are declared in AndroidManifest.xml and the intent creation is correct.

### Issue 3: Layout Not Displaying Correctly
**Solution**: Check that all drawable resources referenced in layouts exist in the drawable folder.

### Issue 4: Material Design Components Not Working
**Solution**: Ensure you have the Material Design dependency in your build.gradle file and are using the correct theme.

## 🎨 Customization Tips

### 1. Change Navigation Timing
```kotlin
// In SplashActivity, change the delay
Handler(Looper.getMainLooper()).postDelayed({
    // Navigation code
}, 3000) // 3 seconds instead of 2
```

### 2. Add Transitions Between Screens
```kotlin
// Add animation when starting new activity
val intent = Intent(this, NextActivity::class.java)
startActivity(intent)
overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
```

### 3. Pass More Data Between Screens
```kotlin
// Add more extras to your intents
intent.putExtra("flavor", "chocolate")
intent.putExtra("description", "Rich Belgian chocolate")
intent.putExtra("image", R.drawable.ic_chocolate)
```

## 📱 Testing Your Navigation

1. **Test on Device**: Run the app on a physical device to test touch interactions
2. **Test Back Navigation**: Use the back button to ensure proper navigation flow
3. **Test Data Passing**: Verify that data is correctly passed between screens
4. **Test Form Validation**: Try submitting the order form with empty fields

## 🔄 Next Steps

After implementing basic navigation, consider adding:

- **Animations**: Smooth transitions between screens
- **Data Persistence**: Save order details locally
- **Image Loading**: Load actual ice cream images
- **API Integration**: Connect to a backend service
- **Push Notifications**: Order status updates

---

**Happy Coding! 🍦✨**








