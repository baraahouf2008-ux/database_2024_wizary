package com.example.myapplication

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import kotlinx.android.synthetic.main.activity_main.*

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        button.setOnClickListener {
            val i=Intent(this,AddActivity::class.java)
            startActivity(i)
        }

        button2.setOnClickListener {
            val inentt=Intent(this,ShowActivity::class.java)
            startActivity(inentt)
        }



    }
}