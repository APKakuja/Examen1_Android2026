package com.iticbcn.examen1_android.tasks

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.iticbcn.examen1_android.R
import com.iticbcn.examen1_android.data.Tasca

class TascaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

    private val tsNom: TextView =
        itemView.findViewById(
            R.id.tsNom
        )

    private val tsCategoria: TextView =
        itemView.findViewById(
            R.id.tsCategoria
        )

    private val tsEstat: TextView =
        itemView.findViewById(
            R.id.tsEstat
        )

    fun renderitza(tasca: Tasca) {

        tsNom.text = tasca.nom
    }
}
