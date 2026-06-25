package com.example.geminichat

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        // Make system status bar dark to blend with dark mode
        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN or View.SYSTEM_UI_FLAG_LAYOUT_STABLE
        window.statusBarColor = android.graphics.Color.TRANSPARENT

        val topLogo = findViewById<View>(R.id.top_logo_layout)
        val orbContainer = findViewById<View>(R.id.orb_container)
        val outerGlow = findViewById<View>(R.id.orb_outer_glow)
        val tagline = findViewById<View>(R.id.tagline)
        val featuresLayout = findViewById<View>(R.id.features_layout)
        val btnGetStarted = findViewById<Button>(R.id.btn_get_started)

        // Staggered Entrance Animations
        val fadeInLogo = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        topLogo.startAnimation(fadeInLogo)

        orbContainer.visibility = View.INVISIBLE
        orbContainer.postDelayed({
            orbContainer.visibility = View.VISIBLE
            val fadeInOrb = AnimationUtils.loadAnimation(this, R.anim.fade_in)
            orbContainer.startAnimation(fadeInOrb)

            // Start pulsing outer glow after it fades in
            val pulse = AnimationUtils.loadAnimation(this, R.anim.orb_pulse)
            outerGlow.startAnimation(pulse)
        }, 300)

        tagline.visibility = View.INVISIBLE
        tagline.postDelayed({
            tagline.visibility = View.VISIBLE
            val fadeInTagline = AnimationUtils.loadAnimation(this, R.anim.fade_in)
            tagline.startAnimation(fadeInTagline)
        }, 600)

        featuresLayout.visibility = View.INVISIBLE
        featuresLayout.postDelayed({
            featuresLayout.visibility = View.VISIBLE
            val fadeInFeatures = AnimationUtils.loadAnimation(this, R.anim.fade_in)
            featuresLayout.startAnimation(fadeInFeatures)
        }, 900)

        btnGetStarted.visibility = View.INVISIBLE
        btnGetStarted.postDelayed({
            btnGetStarted.visibility = View.VISIBLE
            val fadeInButton = AnimationUtils.loadAnimation(this, R.anim.fade_in)
            btnGetStarted.startAnimation(fadeInButton)
        }, 1200)

        // Setup click listener for navigation
        btnGetStarted.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
            finish()
        }
    }
}
