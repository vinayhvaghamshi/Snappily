package com.reload.snappily

import android.app.Activity
import android.os.Bundle
import androidx.fragment.app.FragmentActivity

class SplashScreenActivity : FragmentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash_screen)
    }
}
