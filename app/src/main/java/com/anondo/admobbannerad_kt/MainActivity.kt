package com.anondo.admobbannerad_kt

import android.os.Bundle
import android.widget.FrameLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private var adView: AdView? = null
    lateinit var ad_view_container : FrameLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        ad_view_container = findViewById(R.id.ad_view_container)


        CoroutineScope(Dispatchers.IO).launch {
            MobileAds.initialize(this@MainActivity) {}
        }

        val adView = AdView(this)
        adView.adUnitId = "ca-app-pub-3940256099942544/9214589741"

        adView.setAdSize(AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(this, 360))
        this.adView = adView

        ad_view_container.removeAllViews()
        ad_view_container.addView(adView)

        val adRequest = AdRequest.Builder().build()
        adView.loadAd(adRequest)

    }
}

/* Bannar ad id = "ca-app-pub-3940256099942544/9214589741"*/