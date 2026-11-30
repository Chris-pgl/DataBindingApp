package com.example.databindingapp

import androidx.databinding.BaseObservable
import androidx.databinding.Bindable
import com.example.databindingapp.BR

class Person(
    name: String = "",
    email: String = ""
) : BaseObservable() {

    @get:Bindable
    var name: String = name
        set(value) {
            field = value
            notifyPropertyChanged(BR.name)
        }

    @get:Bindable
    var email: String = email
        set(value) {
            field = value
            notifyPropertyChanged(BR.email)
        }
}