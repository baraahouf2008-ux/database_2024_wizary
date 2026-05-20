package com.example.myapplication

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(context: Context):SQLiteOpenHelper(context, DATABASE_NAME,null, VERSION) {


    companion object{

        private val DATABASE_NAME="hospital.db"
        private val DATABASE_TABLE_NAME="patient"
        val VERSION=45
        val KET_ID="id"
        val NAME="name"
        val MEDiCINE="medicine"
        val ROOM="room"
        private val CREATE_TABLE="CREATE TABLE $DATABASE_TABLE_NAME ($KET_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$NAME TEXT NOT NULL, " + "$MEDiCINE TEXT NOT NULL, " + "$ROOM INTEGER);"

    }

    override fun onCreate(p0: SQLiteDatabase?) {
        p0!!.execSQL(CREATE_TABLE)
    }

    override fun onUpgrade(p0: SQLiteDatabase?, p1: Int, p2: Int) {
        p0!!.execSQL("drop table if exists $DATABASE_TABLE_NAME")
onCreate(p0)
    }


    fun add(p:PatientModel) {
        val db = this.writableDatabase
        val value = ContentValues()
        value.apply {
            put(NAME, p.name)
            put(MEDiCINE, p.medicine)
            put(ROOM, p.room)
            db.insert(DATABASE_TABLE_NAME, null, value)
            db.close()
        }
    }
        fun delete(p:Int){
            val db=writableDatabase
            db.execSQL("delete from $DATABASE_TABLE_NAME where $KET_ID=\"$p\";")
            db.close()
        }

        fun show():MutableList<PatientModel>{
            val array=ArrayList<PatientModel>()
            val db=writableDatabase
            val q="select * from $DATABASE_TABLE_NAME"
            val c=db.rawQuery(q,null)

            if (c.moveToFirst()){
                do {
                    val id=c.getInt(c.getColumnIndexOrThrow(KET_ID))
                    val name=c.getString(c.getColumnIndexOrThrow(NAME))
                    val medicine=c.getString(c.getColumnIndexOrThrow(MEDiCINE))
                    val room=c.getInt(c.getColumnIndexOrThrow(ROOM))
                    array.add(PatientModel(id, name, medicine, room))
                }while (c.moveToNext())

            }
            db.close()
            c.close()
            return array
        }
    }
