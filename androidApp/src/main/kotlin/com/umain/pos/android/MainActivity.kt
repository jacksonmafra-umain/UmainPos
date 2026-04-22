package com.umain.pos.android

import android.app.Application
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.umain.pos.App
import com.umain.pos.initKoin
import org.koin.android.ext.koin.androidContext

class UmainPosApp : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin { androidContext(this@UmainPosApp) }
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { App() }
    }
}
