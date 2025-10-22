package com.example.e_helper

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.appcompat.widget.Toolbar
import com.example.e_helper.Connection.FormaAdapter
import com.example.e_helper.databinding.ActivityMainAdministratorBinding
import com.example.e_helper.databinding.FragmentAllUsersBinding
import com.google.android.material.navigation.NavigationView
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

class MainAdministratorActivity : AppCompatActivity(), NavigationView.OnNavigationItemSelectedListener {
    private lateinit var drawerLayout: DrawerLayout

    lateinit var binding: ActivityMainAdministratorBinding
    val db = Firebase.firestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainAdministratorBinding.inflate(layoutInflater)

        setContentView(binding.root)



        val toolbar = findViewById<Toolbar>(R.id.toolbar) // Ignore red line errors
        setSupportActionBar(toolbar)

        drawerLayout = findViewById(R.id.drawer_layout)
        val navigationView = findViewById<NavigationView>(R.id.nav_view)
        navigationView.setNavigationItemSelectedListener(this)

        val toggle = ActionBarDrawerToggle(
            this, drawerLayout, toolbar, R.string.open_nav, R.string.close_nav
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        if (savedInstanceState == null) {
            val userId = intent.getStringExtra("userId")
            if (userId != null) {
                // Don't replace with UserQuestionsFragment() here
                val fragment = QuestionsAdminFragment()
                val bundle = Bundle()
                bundle.putString("userId", userId)
                fragment.arguments = bundle
                supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, fragment) // Use the fragment instance created above
                    .commit()
                navigationView.setCheckedItem(R.id.nav_questions)
            }
        }
    }
    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.nav_questions -> {
                supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, QuestionsAdminFragment())
                    .commit()
            }
            R.id.nav_questionsdone -> {
                supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, HomeAdminFragment())
                    .commit()
            }
            R.id.nav_rating -> {
                supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, RatingFragment())
                    .commit()
            }
            R.id.nav_allUsers -> {
                supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, AllUsersFragment())
                    .commit()
            }
            R.id.nav_logout -> {
                val sharedPref = getSharedPreferences("AppPrefs", Context.MODE_PRIVATE)
                with(sharedPref.edit()) {
                    clear()
                    apply()
                }
                val intent = Intent(this,AuthorizationActivity::class.java)
                startActivity(intent)
            }

        }
        drawerLayout.closeDrawer(GravityCompat.START)
        return true
    }
    override fun onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START)
        } else {
            super.onBackPressed()
        }
    }
}