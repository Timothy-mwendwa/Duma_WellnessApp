package com.example.duma_wellnessapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Checkable
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {
    //  variable to store the interstitial ad and we set it to be null
    private var mInterstitialAd: InterstitialAd? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        MobileAds.initialize(this)
        val adView = findViewById<AdView>(R.id.adview)
        val adRequest = AdRequest.Builder().build()
        adView.loadAd(adRequest)
        loadInterstitialAd()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        Adding Functionality to the Healthy Recipe button
        val healthy_recipes = findViewById<Button>(R.id.recipes)
        healthy_recipes.setOnClickListener {
            val intent = Intent(applicationContext, HealthyRecipes::class.java)
            startActivity(intent)
            showInterstitialAd()
        }

        val nutrition_advice = findViewById<Button>(R.id.advice)
        nutrition_advice.setOnClickListener {
            val intent = Intent(applicationContext, NutritionAdvice::class.java)
            startActivity(intent)
        }

        val meditation = findViewById<Button>(R.id.meditation)
        meditation.setOnClickListener {
            val intent = Intent(applicationContext, Meditation::class.java)
            startActivity(intent)

        }

        val hydration_alerts = findViewById<Button>(R.id.alerts)
        hydration_alerts.setOnClickListener {
            val intent = Intent(applicationContext, HydrationAlerts::class.java)
            startActivity(intent)
        }

        val start_exercise = findViewById<Button>(R.id.exercise)
        start_exercise.setOnClickListener {
            val intent = Intent(applicationContext, StartExercise::class.java)
            startActivity(intent)

        }

        val daily_motivation = findViewById<Button>(R.id.motivation)
        daily_motivation.setOnClickListener {
            val intent = Intent(applicationContext, DailyMotivation::class.java)
            startActivity(intent)
        }

        val weekly_goals = findViewById<Button>(R.id.goals)
        weekly_goals.setOnClickListener {
            val intent  = Intent(applicationContext, WeeklyGoals::class.java)
            startActivity(intent)
        }

        val check_progress = findViewById<Button>(R.id.progress)
        check_progress.setOnClickListener {
            val intent = Intent(applicationContext, CheckProgress::class.java)
            startActivity(intent)
        }
    }
    // function to load interstitial ad from Google
    fun loadInterstitialAd(){
        val adRequest = AdRequest.Builder().build()
        InterstitialAd.load(
            this,
            "ca-app-pub-3940256099942544/1033173712",
            adRequest,
            object: InterstitialAdLoadCallback() {
                override fun onAdLoaded(ad: InterstitialAd) {
                    mInterstitialAd = ad
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    mInterstitialAd = null
                }
            }
        )
    }
    // function check if the ad is loaded and ensures the add doesn't load again
    fun showInterstitialAd() {
        if (mInterstitialAd != null) {
            mInterstitialAd?.show(this)
        }
    }
}