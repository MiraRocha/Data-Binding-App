package com.example.databindingapp

import android.content.Context
import android.view.View
import android.webkit.WebView
import android.widget.Toast

class VehicleClickHandlers(var context: Context) {

    fun displayToastMsg(view: View){
        Toast.makeText(context, "you Clicked the button", Toast.LENGTH_SHORT).show()
    }

}