package me.bpxdevjr.cafe_express_2.views

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import me.bpxdevjr.cafe_express_2.R

class MainActivity : AppCompatActivity() {

    private lateinit var btnVoirNotreMenu: Button
    private lateinit var btnVoirNotrePatisserie: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnVoirNotreMenu = findViewById<Button>(R.id.btnVoirMenu)
        btnVoirNotrePatisserie = findViewById(R.id.btnVoirPatisserie)

        btnVoirNotreMenu.setOnClickListener {
            val intent = Intent(this, MenuActivity::class.java)
            startActivity(intent)
        }

        btnVoirNotrePatisserie.setOnClickListener {
            val intent = Intent(this, PatisserieActivity::class.java)
            startActivity(intent)
        }
    }
}