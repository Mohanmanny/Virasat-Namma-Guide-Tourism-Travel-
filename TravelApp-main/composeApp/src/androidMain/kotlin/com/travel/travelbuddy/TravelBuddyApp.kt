package com.travel.travelbuddy

import android.app.Application
//import di.initKoin

class TravelBuddyApp : Application() {

    companion object {
        lateinit var INSTANCE: TravelBuddyApp
    }

    override fun onCreate() {
        super.onCreate()
        INSTANCE = this
    }
}
