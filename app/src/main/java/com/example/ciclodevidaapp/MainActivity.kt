package com.example.ciclodevidaapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val TAG = "CicloDeVida"
    private val MEU_NOME = "Lucas"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        Log.d(TAG, "onCreate: MainActivity - $MEU_NOME")

        val button = findViewById<Button>(R.id.button_to_activity2)
        button.setOnClickListener {
            val intent = Intent(this, MainActivity2::class.java)
            startActivity(intent)
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart: MainActivity - $MEU_NOME")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume: MainActivity - $MEU_NOME")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause: MainActivity - $MEU_NOME")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop: MainActivity - $MEU_NOME")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy: MainActivity - $MEU_NOME")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(TAG, "onRestart: MainActivity - $MEU_NOME")
    }
}