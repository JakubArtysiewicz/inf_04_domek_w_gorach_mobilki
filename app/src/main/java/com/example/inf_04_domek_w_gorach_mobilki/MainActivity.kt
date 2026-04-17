package com.example.inf_04_domek_w_gorach_mobilki

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        var liczba_polubien = 0
        findViewById<Button>(R.id.polubButton).setOnClickListener {
            liczba_polubien += 1
            findViewById<TextView>(R.id.polubienia).text = "" + liczba_polubien + " Polubień"
        }
        findViewById<Button>(R.id.usunButton).setOnClickListener {
            if(liczba_polubien>0) {
                liczba_polubien -= 1
            }
            findViewById<TextView>(R.id.polubienia).text = "" + liczba_polubien + " Polubień"
        }
        findViewById<TextView>(R.id.polubienia).text = "" + liczba_polubien + " Polubień"
    }
}