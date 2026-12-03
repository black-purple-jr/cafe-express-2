package me.bpxdevjr.cafe_express_2.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import me.bpxdevjr.cafe_express_2.R
import me.bpxdevjr.cafe_express_2.data.Patisserie

class PatisserieAdapter(
    private val patisseries: List<Patisserie>,
    private val onClic: (Patisserie) -> Unit
) : RecyclerView.Adapter<PatisserieAdapter.PatisserieViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PatisserieViewHolder {
        val vue = LayoutInflater.from(parent.context).inflate(R.layout.patisserie_item, parent, false)
        return PatisserieViewHolder(vue)

    }

    override fun onBindViewHolder(holder: PatisserieViewHolder, position: Int) {
        val patisserie = patisseries[position]
        holder.txtNom.text = patisserie.nom
        holder.txtDescription.text = patisserie.description
        holder.txtPrix.text = "${patisserie.prix} DH"
        holder.imgPatisserie.setImageResource(patisserie.image)

        holder.itemView.setOnClickListener { onClic(patisserie) }
    }

    override fun getItemCount(): Int = patisseries.size

    class PatisserieViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {
        val imgPatisserie: ImageView = itemView.findViewById(R.id.imgPatisserie)
        val txtNom: TextView = itemView.findViewById(R.id.txtNom)
        val txtDescription: TextView = itemView.findViewById(R.id.txtDescription)
        val txtPrix: TextView = itemView.findViewById(R.id.txtPrix)
    }

}