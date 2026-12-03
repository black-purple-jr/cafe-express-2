package me.bpxdevjr.cafe_express_2.views

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar
import me.bpxdevjr.cafe_express_2.R

class RecapActivity : AppCompatActivity() {

    private lateinit var txtTotal: TextView
    private lateinit var txtChoix: TextView
    private lateinit var btnTerminer: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_recap)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val toolbar: MaterialToolbar = findViewById(R.id.toolbar)
        toolbar.setNavigationOnClickListener {
            finish()
        }

        txtTotal = findViewById(R.id.txtTotal)
        txtChoix = findViewById(R.id.txtChoix)
        btnTerminer = findViewById(R.id.btnTerminer)

        val total = intent.getIntExtra("total", 0)
        val nom = intent.getStringExtra("nom")

        txtTotal.text = "$total MAD"
        txtChoix.text = nom


        btnTerminer.setOnClickListener {
            Toast.makeText(this, "Votre commande est en cours de traitement", Toast.LENGTH_SHORT).show()
        }
    }
}