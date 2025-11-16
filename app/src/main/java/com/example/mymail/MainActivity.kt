package com.example.mymail



import android.os.Bundle
import android.view.Menu
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {
    private lateinit var toggle: ActionBarDrawerToggle

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val drawerLayout: DrawerLayout = findViewById(R.id.drawer_layout)
        val navigationView: NavigationView = findViewById(R.id.nav_view)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        toggle = ActionBarDrawerToggle(
            this,
            drawerLayout,
            toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()


        //Obtener el header del navigationView
        val headerView = navigationView.getHeaderView(0)

        //Buscar el spinner en el header
        val spinnerEmails: Spinner = headerView.findViewById(R.id.spinnerEmails)

        //Lista de correos
        val emails = listOf(
            "carladom@gmail.com", "alu123@ieselcaminas.org", "correocarla@gmail.es"
        )

        //Crear un adaptador para el spinner
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, emails)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        //Aplicar el adaptador al spinner
        spinnerEmails.adapter = adapter

        //Manejar la seleccion de correo
        spinnerEmails.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View,
                position: Int,
                id: Long
            ) {
                val selectedEmail = emails[position]
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                TODO("Not yet implemented")
            }
        }

        // Icono del menú lateral (hamburguesa)
        supportActionBar?.setHomeAsUpIndicator(R.drawable.ic_menu)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        //Manejar seleccion de items
        navigationView.setNavigationItemSelectedListener { menuItem ->
            val fragment = when (menuItem.itemId) {
                R.id.it_inbox -> {
                    supportActionBar?.title = "Inbox"
                    InboxFragment()
                }
                R.id.it_outbox -> {
                    supportActionBar?.title = "Outbox"
                    OutboxFragment()
                }
                R.id.it_trash -> {
                    supportActionBar?.title = "Trash"
                    TrashFragment()
                }
                R.id.it_spam ->{
                    supportActionBar?.title = "Spam"
                    SpamFragment()
                }
                else -> null
            }
            fragment?.let {
                supportFragmentManager.beginTransaction()
                    .replace(R.id.nav_host_fragment, it)
                    .commit()
            }
            drawerLayout.closeDrawers()
            true

        }
    }

    // Cargar el menú (tres puntos)
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        this.menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }
}






