package com.example.shem_wellness

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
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

    private var myInsterstitialAd: InterstitialAd? =null

   override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //code comes here

        //initialize mobile ads
        MobileAds.initialize(this)

        //load interstitial ad
        loadInterstitialAd()

        //the view to show ads
        val adView: AdView = findViewById(R.id.adView)

        //request an ad from admob
        val adRequest = AdRequest.Builder().build()

        //show the ad from admob in the adview ui
        adView.loadAd(adRequest)

        val healthy_recipies_btn: Button = findViewById(R.id.Healthy_Receipes)

        // create a click listener for it

        healthy_recipies_btn.setOnClickListener {
            val intent = Intent(applicationContext, HealthyRecipiesActivity::class.java)
            startActivity(intent)

            // show Interstitial ad
            showInterstitialAd()

            // end of healthy receipe btn

            val nutrition_advice_btn: Button = findViewById(R.id.nutrition_advice)
            nutrition_advice_btn.setOnClickListener {
                val intent = Intent(applicationContext, NutritionAdviceActivity::class.java)
                startActivity(intent)
            }
            //end of nutrition advice btn

            val meditationBtn: Button = findViewById(R.id.meditation)
            meditationBtn.setOnClickListener {
                val intent = Intent(applicationContext, MeditationActivity::class.java)
                startActivity(intent)
                // end of meditationBtn

            }
            val HydrationBtn: Button = findViewById(R.id.hydration_alert)
            HydrationBtn.setOnClickListener {
                val intent = Intent(applicationContext, HydrationAlertActivity::class.java)
                startActivity(intent)

                //end of hydration
            }
            val StartExerciseBtn: Button = findViewById(R.id.Start_exercise)
            StartExerciseBtn.setOnClickListener {
                val intent = Intent(applicationContext, StartExerciseActivity::class.java)
                startActivity(intent)
                //end of startExerciseBtn
            }
            val DailyMotivationBtn: Button = findViewById(R.id.Daily_motivation)
            DailyMotivationBtn.setOnClickListener {
                val intent = Intent(applicationContext, DailyMotivationActivity::class.java)
                startActivity(intent)
            }
            // end of DailyMotivationBtn


            val CheckProgressBtn: Button = findViewById(R.id.check_progress)
            CheckProgressBtn.setOnClickListener {
                val intent = Intent(applicationContext, CheckProgressActivity::class.java)
                startActivity(intent)

                val contactBtn : Button = findViewById(R.id.contact_us)
                contactBtn.setOnClickListener {
                    val intent = Intent (applicationContext, ContactUsActivity :: class.java)

                    startActivity(intent)
                    showInterstitialAd()
                }
            }
        }


    }

    // function to load interstitial ad
    fun loadInterstitialAd () {
        val adRequest = AdRequest.Builder().build()

        InterstitialAd.load(
            this,
            "ca-app-pub-3940256099942544/1033173712",
            adRequest,
            object : InterstitialAdLoadCallback() {
                override fun onAdLoaded(ad: InterstitialAd) {
                    myInsterstitialAd = ad
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    myInsterstitialAd = null
                }



                
            }
        )
    }

    // function to show the interstitial ad
    fun showInterstitialAd() {
        if (myInsterstitialAd != null) {
            myInsterstitialAd?.show(this)
        } else{
            Toast.makeText(this, "Ad not loaded", Toast.LENGTH_SHORT).show()
        }
    }
}


