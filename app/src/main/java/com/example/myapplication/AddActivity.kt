package com.example.myapplication

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
import android.widget.Toast
import kotlinx.android.synthetic.main.activity_add.*

class AddActivity : AppCompatActivity() {
    lateinit var d: DBHelper
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add)

        d = DBHelper(this)
button4.setOnClickListener {
    val i = Intent(this, MainActivity::class.java)
    startActivity(i)
}
    }

    fun add(view:View) {
        if (editTextTextPersonName.text.isNotEmpty() && editTextTextPersonName2.text.isNotEmpty() &&
            editTextTextPersonName3.text.isNotEmpty()
        ) {
            val name = editTextTextPersonName.text.toString()
            val medicine = editTextTextPersonName2.text.toString()
            val room = editTextTextPersonName3.text.toString().toIntOrNull() ?: return

            d.add(PatientModel(null, name, medicine, room))


        }else{
            Toast.makeText(this,"الله يرضى عليك دخل بيانات",Toast.LENGTH_SHORT).show()
        }

    }


}