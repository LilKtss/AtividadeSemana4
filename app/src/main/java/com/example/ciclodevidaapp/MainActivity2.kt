package com.example.ciclodevidaapp

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity

class MainActivity2 : AppCompatActivity() {

    private val TAG = "CicloDeVida"
    private val MEU_NOME = "Lucas"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)
        Log.d(TAG, "onCreate: MainActivity2 - $MEU_NOME")
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart: MainActivity2 - $MEU_NOME")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume: MainActivity2 - $MEU_NOME")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause: MainActivity2 - $MEU_NOME")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop: MainActivity2 - $MEU_NOME")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy: MainActivity2 - $MEU_NOME")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(TAG, "onRestart: MainActivity2 - $MEU_NOME")
    }
}