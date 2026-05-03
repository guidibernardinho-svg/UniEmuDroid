package com.uniemu

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    external fun startEmulator()
    external fun stopEmulator()

    companion object {
        init {
            System.loadLibrary("uniemu")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        startEmulator()
    }

    override fun onDestroy() {
        stopEmulator()
        super.onDestroy()
    }
}
