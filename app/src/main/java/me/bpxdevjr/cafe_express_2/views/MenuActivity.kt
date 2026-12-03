package me.bpxdevjr.cafe_express_2.views

import android.content.Intent
import android.os.Bundle
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar
import me.bpxdevjr.cafe_express_2.R
import me.bpxdevjr.cafe_express_2.adapters.MenuAdapter
import me.bpxdevjr.cafe_express_2.data.Boisson

class MenuActivity : AppCompatActivity() {

    private lateinit var lvMenu: ListView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        lvMenu = findViewById(R.id.lvMenu)
        val boissons: List<Boisson> = listOf(
            Boisson(
                "Espresso",
                "Court et intense",
                "10 DH",
                R.drawable.espresso
            ),
            Boisson(
                "Café crème",
                "Espresso et lait chaud",
                "12 DH",
                R.drawable.cafe_creme
            ),
            Boisson(
                "Américano",
                "Espresso allongé d'eau chaude",
                "12 DH",
                R.drawable.americano
            ),
            Boisson(
                "Cappuccino",
                "Mousse de lait onctueuse",
                "15 DH",
                R.drawable.cappuccino
            ),
            Boisson(
                "Latte",
                "Beaucoup de lait, doux",
                "15 DH",
                R.drawable.latte
            ),
            Boisson(
                "Moka",
                "Café et chocolat",
                "17 DH",
                R.drawable.moka
            ),
            Boisson(
                "Thé à la menthe",
                "Thé vert, menthe fraîche",
                "8 DH",
                R.drawable.the_a_la_menthe
            ),
            Boisson(
                "Thé vert",
                "Nature, sans sucre",
                "9 DH",
                R.drawable.the_vert
            ),
            Boisson(
                "Chocolat chaud",
                "Cacao et lait",
                "14 DH",
                R.drawable.chocolat_chaud
            ),
            Boisson(
                "Jus d'orange",
                "Pressé minute",
                "12 DH",
                R.drawable.jus_orange
            ),
            Boisson(
                "Smoothie fraise",
                "Fraise, banane, yaourt",
                "18 DH",
                R.drawable.smoothie_fraise
            ),
            Boisson(
                "Eau minérale",
                "50 cl",
                "5 DH",
                R.drawable.eau_minerale
            )
        )

        val toolbar = findViewById<MaterialToolbar>(R.id.topAppBar)
        toolbar.title = getString(R.string.titre_menu)

        lvMenu.adapter = MenuAdapter(this, boissons)

        toolbar.setOnClickListener {
            finish()
        }

        lvMenu.setOnItemClickListener { _, _, position, _ ->
            val boisson = boissons[position]
            val intent = Intent(this, DetailsActivity::class.java)

            intent.putExtra("NOM", boisson.nom)
            intent.putExtra("DESCRIPTION", boisson.description)
            intent.putExtra("PRIX", boisson.prix)
            intent.putExtra("IMAGE", boisson.image)

            startActivity(intent)
        }
    }
}