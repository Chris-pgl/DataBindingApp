package com.example.databindingapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import com.example.databindingapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val activityBinding: ActivityMainBinding

        val p1= Person("Jack","jack@gmail.com")
        /**
         * Questo metodo viene utilizzato per impostare il contenuto della vista
         * su una risorsa specifica tramite il binding.
         */
        activityBinding = DataBindingUtil.setContentView(this, R.layout.activity_main)
        /**
         * Qui passiamo la fonte di dati al binding
         */
        activityBinding.person = p1


        /**
         * associo anche il clickListener di MyClickHandler
         */
        activityBinding.clickHandler = MyClickHandler(this)

    }
}