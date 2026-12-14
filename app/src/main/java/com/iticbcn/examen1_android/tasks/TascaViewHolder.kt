package com.iticbcn.examen1_android.tasks

import android.view.View
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.iticbcn.examen1_android.R
import com.iticbcn.examen1_android.data.Estat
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
        tsCategoria.text = "${tasca.categoria}"
        tsEstat.text = tasca.estat.nom

        when (tasca.estat) {
            is Estat.EnCurs -> {
                tsEstat.setTextColor(
                    ContextCompat.getColor(
                        itemView.context,
                        R.color.encurs
                    )
                )
            }
            is Estat.NoComencada -> {
                tsEstat.setTextColor(
                    ContextCompat.getColor(
                        itemView.context,
                        R.color.nocomencada
                    )
                )
            }
            is Estat.Finalitzada -> {
                tsEstat.setTextColor(
                    ContextCompat.getColor(
                        itemView.context,
                        R.color.finalitzada
                    )
                )
            }
        }
    }

}
