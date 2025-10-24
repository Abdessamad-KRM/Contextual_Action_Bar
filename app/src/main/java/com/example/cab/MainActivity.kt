package com.example.cab

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.view.ActionMode
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private var actionmode:android.view.ActionMode ?= null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val btn : Button = findViewById<Button>(R.id.btnShowMenu)
        btn.setOnClickListener {
            if (actionmode == null){
                actionmode = startActionMode(actionModecallback)
            }
        }
    }
    private val actionModecallback = object : android.view.ActionMode.Callback{
        override fun onCreateActionMode(mode: android.view.ActionMode, menu: Menu): Boolean {
            mode.menuInflater.inflate(R.menu.context_menu,menu)
            return true
        }

        override fun onPrepareActionMode(mode: android.view.ActionMode, menu: Menu) = false

        override fun onActionItemClicked(mode: android.view.ActionMode, item: MenuItem): Boolean {
            return when (item.itemId) {
                R.id.supprimer -> {
                    Toast.makeText(this@MainActivity, "Supprimer sélectionné", Toast.LENGTH_SHORT).show()
                    mode.finish()
                    true
                }
                R.id.modifier -> {
                    Toast.makeText(this@MainActivity, "Modifier sélectionné", Toast.LENGTH_SHORT).show()
                    mode.finish()
                    true
                }
                else -> false
            }
        }

        override fun onDestroyActionMode(mode: android.view.ActionMode) {
            actionmode = null
        }
    }
}