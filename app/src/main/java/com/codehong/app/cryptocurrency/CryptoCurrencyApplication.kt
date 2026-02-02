package com.codehong.app.cryptocurrency

import android.app.Application
import com.codehong.library.network.NetworkManager
import com.codehong.library.network.debug.TimberConfig
import com.codehong.library.network.debug.TimberUtil
import com.hongji.library.util.network.NetworkConfig
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class CryptoCurrencyApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        TimberUtil.init(
            config = TimberConfig.Builder()
                .packageName(this.packageName)
                .tag("코인앱")
                .isEnabled(true)
                .build()
        )

        NetworkManager.init(
            this,
            NetworkConfig.Builder()
                .isEnabledLogging(true)
                .isEnabledLoggingLineBreak(true)
                .isEnabledLoggingJsonFormatter(true)
                .build()
        )
    }
}