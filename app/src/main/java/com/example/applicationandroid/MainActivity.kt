package com.example.applicationandroid

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.applicationandroid.feature.ui.ParrotFragment
import com.example.applicationandroid.feature.ui.Screen

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            navigate(Screen.PARROT_LIST)
        }
    }

    private fun navigate(screen: Screen) {
        val fragment = when (screen) {
            Screen.PARROT_LIST -> ParrotFragment()
        }

        supportFragmentManager.beginTransaction()
            .replace(R.id.container, fragment)
            .commit()
    }
}
