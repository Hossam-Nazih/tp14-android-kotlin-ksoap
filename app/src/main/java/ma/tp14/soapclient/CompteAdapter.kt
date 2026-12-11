package ma.tp14.soapclient

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CompteAdapter(
    private var comptes: List<Compte>,
    private val onDelete: (Compte) -> Unit
) : RecyclerView.Adapter<CompteAdapter.VH>() {

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val titre: TextView = v.findViewById(R.id.titre)
        val details: TextView = v.findViewById(R.id.details)
        val supprimer: Button = v.findViewById(R.id.supprimer)
    }

    fun update(list: List<Compte>) { comptes = list; notifyDataSetChanged() }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(LayoutInflater.from(parent.context).inflate(R.layout.item_compte, parent, false))

    override fun onBindViewHolder(h: VH, position: Int) {
        val c = comptes[position]
        h.titre.text = "Compte #${c.id} - ${c.type}"
        h.details.text = "Solde : %.2f DH   |   Cree le ${c.dateCreation}".format(c.solde)
        h.supprimer.setOnClickListener { onDelete(c) }
    }

    override fun getItemCount() = comptes.size
}
