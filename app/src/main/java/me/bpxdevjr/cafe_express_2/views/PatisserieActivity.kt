package me.bpxdevjr.cafe_express_2.views

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import me.bpxdevjr.cafe_express_2.R
import me.bpxdevjr.cafe_express_2.adapters.PatisserieAdapter
import me.bpxdevjr.cafe_express_2.data.Patisserie

class PatisserieActivity : AppCompatActivity() {

    private lateinit var rvPatisseries: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_patisserie)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        rvPatisseries = findViewById(R.id.rvPatisseries)

        val patisseries: MutableList<Patisserie> = mutableListOf(
            Patisserie(
                "Pain au chocolat",
                "Pâte feuilletée, chocolat noir",
                5,
                R.drawable.pain_au_chocolat
            ),
            Patisserie("Schnèque", "Beur, sucre et chocolat", 4, R.drawable.schneque),
            Patisserie("Croissant", "Pur beurre, feuilleté", 5, R.drawable.croissant),
            Patisserie("Msemen", "Crêpe feuilletée, miel ou confiture", 7, R.drawable.msemen),
            Patisserie("Baghrir", "Crêpe aux mille trous, miel et beurre", 6, R.drawable.baghrir),
            Patisserie(
                "Cornes de gazelle",
                "Amande et fleur d'oranger",
                4,
                R.drawable.cornes_de_gazelle
            ),
            Patisserie(
                "Éclair au chocolat",
                "Crème pâtissière, glaçage chocolat",
                12,
                R.drawable.eclaire_de_chocolat
            ),
            Patisserie("Tarte au citron", "Crème de citron, meringue", 15, R.drawable.tarte_citron),
            Patisserie(
                "Millefeuille",
                "Crème vanille, pâte croustillante",
                8,
                R.drawable.milles_feuilles
            ),
            Patisserie(
                "Cheesecake fraise",
                "Base biscuit, coulis de fraise",
                20,
                R.drawable.cheesecake_fraise
            ),
            Patisserie(
                "Muffin chocolat",
                "Moelleux, pépites de chocolat",
                10,
                R.drawable.muffin_chocolat
            ),
            Patisserie("Brownie", "Fondant, noix", 15, R.drawable.brownie),
            Patisserie(
                "Chausson aux pommes",
                "Pâte feuilletée, compote de pommes",
                8,
                R.drawable.chausson_pommes
            )
        )

        val toolbar = findViewById<MaterialToolbar>(R.id.topAppBar)
        toolbar.setNavigationOnClickListener { finish() }

        rvPatisseries.layoutManager = LinearLayoutManager(this)
        rvPatisseries.adapter = PatisserieAdapter(patisseries) {patisserie ->
            val intent = Intent(this, DetailsActivity::class.java)

            intent.putExtra("NOM", patisserie.nom)
            intent.putExtra("DESCRIPTION", patisserie.description)
            intent.putExtra("PRIX", patisserie.prix)
            intent.putExtra("IMAGE", patisserie.image)

            startActivity(intent)
        }
    }
}