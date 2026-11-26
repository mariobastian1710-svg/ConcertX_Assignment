package com.example.concertx_xml

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context): SQLiteOpenHelper(context, "users.db", null, 1) {
    override fun onCreate(database: SQLiteDatabase?) {
        database?.execSQL("CREATE TABLE IF NOT EXISTS users(" + "id INTEGER PRIMARY KEY AUTOINCREMENT," + "username TEXT," + "password TEXT" + ")")
    }

    override fun onUpgrade(database: SQLiteDatabase?, oldVer: Int, newVer: Int) {
        database?.execSQL("DROP TABLE IF EXISTS users")
//        onCreate(database)
    }

    fun add(username: String, password: String) {
        val database = readableDatabase
        val conVal = ContentValues()
        conVal.put("username", username)
        conVal.put("password", password)

        database.insert("", null, conVal)
    }

    fun readAll(): ArrayList<User> {
        val database = readableDatabase
        val cursor = database.rawQuery("SELECT * FROM users", null)

        cursor.moveToFirst()
        val userList = ArrayList<User>()
        while(cursor.moveToNext()) {
            val id = cursor.getInt(cursor.getColumnIndexOrThrow("id")) // what
            val username = cursor.getString(cursor.getColumnIndexOrThrow("username"))
            val password = cursor.getString(cursor.getColumnIndexOrThrow("password"))
            userList.add(User(id, username, password))
        }
        return userList
    }

    fun update(id: Int, username: String, password: String) {
        val database = writableDatabase

        val conVal = ContentValues()
        conVal.put("username", username)
        conVal.put("password", password)

        database.update("users", conVal, "id=?",arrayOf(id.toString()))
    }

    fun delete(id: Int) {
        val database = writableDatabase

        database.delete("users", "id=?", arrayOf(id.toString()))
    }
}