package com.example.databindingapp

import android.content.Context
import android.view.View
import android.widget.Toast

class MyClickHandler(context: Context) {


    val onButtonClick = View.OnClickListener {
        Toast.makeText(context, "First Button Clicked", Toast.LENGTH_SHORT).show()
    }
}