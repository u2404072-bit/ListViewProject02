package com.example.listviewproject02

import android.os.Bundle
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    lateinit var userArrayList: ArrayList<User>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val name =arrayOf("Sakib","Rakib","Rony","Shimul","Tony")

        val lastMsg = arrayOf("Good Morning","Good Evening","Good Night","Hi everyOne","Hi Who are You")

        val lastMsgTime = arrayOf("8:00 AM","9:00 AM","10:00 AM","11:00 AM","12:00 PM")

        val phoneNumber = arrayOf("01711666666","68484646546","654687465754","97555983665","698765165786546")

        val imgId = intArrayOf(R.drawable.pic1,R.drawable.pic2,R.drawable.pic3,
                              R.drawable.pic4,R.drawable.pic5)

        userArrayList = ArrayList()

        for(eachIndex in name.indices){
            val user = User(name[eachIndex],lastMsg[eachIndex],lastMsgTime[eachIndex],
                phoneNumber[eachIndex], imgId[eachIndex])

            userArrayList.add(user)

        }

        val listView = findViewById<ListView>(R.id.listView)
        listView.isClickable = true
        listView.adapter = MyAdapter(this,userArrayList)



    }
}