package com.example.myapplication

import android.app.AlertDialog
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import kotlinx.android.synthetic.main.item_layout.view.*

class CustomAdapter(context: Context, private val objects: MutableList<PatientModel>) :
    ArrayAdapter<PatientModel>(context, R.layout.item_layout, objects) {
    lateinit var my:DBHelper
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        my= DBHelper(context)
        val d=getItem(position)
        val l=LayoutInflater.from(context)
        val view=l.inflate(R.layout.item_layout,parent,false)

        view.textView11.text= d!!.name

        view.imageView3.setOnClickListener {
            val build=AlertDialog.Builder(context)
            build.setTitle("تنبيه!!")
            build.setMessage("هل تريد حذف العنصر؟")
            build.setPositiveButton("نعم"){_:DialogInterface,_:Int->
                my.delete(d!!.id!!)
                objects.removeAt(position)
                notifyDataSetChanged()
            }
            build.setNeutralButton("لا",null)

                val dialog=build.create()
            dialog.show()
        }

        view.imageView2.setOnClickListener {
            val inte=Intent(context,DetailsActivity::class.java)
            inte.apply {
                putExtra("id",d.id)
                putExtra("name",d.name)
                putExtra("medicine",d.medicine)
                putExtra("room",d.room)
            }
            context.startActivity(inte)
        }

            return view
    }
}