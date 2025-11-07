package com.example.searchproject

import android.util.Log

class Movie {
    var name = String()
    var rating:Double = 9.1
    var descr = String()

    fun getNamee(): String{
        return name
    }
    fun setNamee(input: String){
       name = input
    }

    fun getRatingg(): Double{
        return rating
    }
    fun setRatingg(input: Double){
        rating = input
    }

    fun getDescrr(): String{
        return descr
    }
    fun setDescrr(input: String){
        descr = input
    }
}