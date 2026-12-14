package com.example.revistauteq

import android.content.Intent
import android.graphics.Typeface
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

fun AppCompatActivity.configurarLista(
    titulo: String,
    pestanaActiva: Int, // 0 = Revistas, 1 = Ediciones, 2 = Articulos
    adaptador: RecyclerView.Adapter<*>,
    recargar: () -> Unit
) {
    setContentView(R.layout.activity_lista)

    val encabezado = findViewById<TextView>(R.id.encabezado)
    encabezado?.text = titulo

    findViewById<TextView>(R.id.estado)?.setOnClickListener { recargar() }

    findViewById<RecyclerView>(R.id.lista)?.apply {
        layoutManager = LinearLayoutManager(this@configurarLista)
        adapter = adaptador
    }

    // Configurar pestañas inferiores
    val tabRevistas = findViewById<android.view.View>(R.id.btnTabRevistas)
    val tabEdiciones = findViewById<android.view.View>(R.id.btnTabEdiciones)
    val tabArticulos = findViewById<android.view.View>(R.id.btnTabArticulos)

    val iconRevistas = findViewById<ImageView>(R.id.iconTabRevistas)
    val lblRevistas = findViewById<TextView>(R.id.lblTabRevistas)
    val iconEdiciones = findViewById<ImageView>(R.id.iconTabEdiciones)
    val lblEdiciones = findViewById<TextView>(R.id.lblTabEdiciones)
    val iconArticulos = findViewById<ImageView>(R.id.iconTabArticulos)
    val lblArticulos = findViewById<TextView>(R.id.lblTabArticulos)

    val verde = ContextCompat.getColor(this, R.color.primary_green)
    val gris = ContextCompat.getColor(this, R.color.text_muted)

    fun resaltarTab(v: android.view.View?, icon: ImageView?, lbl: TextView?, activo: Boolean) {
        if (activo) {
            v?.setBackgroundResource(R.drawable.bg_tab_active)
            icon?.setColorFilter(verde)
            lbl?.setTextColor(verde)
            lbl?.setTypeface(null, Typeface.BOLD)
        } else {
            v?.background = null
            icon?.setColorFilter(gris)
            lbl?.setTextColor(gris)
            lbl?.setTypeface(null, Typeface.NORMAL)
        }
    }

    resaltarTab(tabRevistas, iconRevistas, lblRevistas, pestanaActiva == 0)
    resaltarTab(tabEdiciones, iconEdiciones, lblEdiciones, pestanaActiva == 1)
    resaltarTab(tabArticulos, iconArticulos, lblArticulos, pestanaActiva == 2)

    tabRevistas?.setOnClickListener {
        if (pestanaActiva != 0) {
            val i = Intent(this, RevistasActivity::class.java)
            i.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(i)
        }
    }

    tabEdiciones?.setOnClickListener {
        if (pestanaActiva != 1) {
            val i = Intent(this, IssuesActivity::class.java)
            i.putExtra("journal_id", "3")
            i.putExtra("titulo", "Ediciones recientes")
            i.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(i)
        }
    }

    tabArticulos?.setOnClickListener {
        if (pestanaActiva != 2) {
            val i = Intent(this, PubsActivity::class.java)
            i.putExtra("issue_id", "126")
            i.putExtra("titulo", "Artículos recientes")
            i.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(i)
        }
    }

    ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.raiz)) { v, w ->
        val i = w.getInsets(WindowInsetsCompat.Type.systemBars())
        v.setPadding(i.left, 0, i.right, i.bottom)
        w
    }
}