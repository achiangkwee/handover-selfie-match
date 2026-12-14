package com.example.rental.verify

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("handover-selfie-match", "engine ready=$ok ($message)") }
    }
}
