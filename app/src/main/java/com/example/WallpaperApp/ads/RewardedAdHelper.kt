package com.example.WallpaperApp.ads

import android.app.Activity
import android.widget.Toast
import com.example.WallpaperApp.ui.MainActivity
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.rewarded.RewardedAd
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback

object RewardedAdHelper {
    private var rewardedAd: RewardedAd? = null
    private val adUnitId = "ca-app-pub-3940256099942544/5224354917"

    fun loadAd(activity: Activity){
        val adRequest = AdRequest.Builder().build()
        RewardedAd.load(activity, adUnitId, adRequest, object : RewardedAdLoadCallback(){
            override fun onAdFailedToLoad(p0: LoadAdError) {
                rewardedAd = null
            }

            override fun onAdLoaded(ad: RewardedAd) {
                rewardedAd = ad
            }
        })

    }
    fun showAd(activity: Activity, onReward: () -> Unit) {
        val ad = rewardedAd
        if (ad != null) {
            ad.fullScreenContentCallback = object : FullScreenContentCallback() {
                override fun onAdDismissedFullScreenContent() {
                    onReward()
                    rewardedAd = null
                    loadAd(activity)
                }


                override fun onAdShowedFullScreenContent() {
                    rewardedAd = null
                }
            }

            ad.show(activity) { rewardItem ->}

        } else {
            Toast.makeText(activity, "Quảng cáo chưa sẵn sàng", Toast.LENGTH_SHORT).show()
            loadAd(activity)
        }
    }

}
