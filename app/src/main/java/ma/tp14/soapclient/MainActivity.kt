package ma.tp14.soapclient

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlin.concurrent.thread

class MainActivity : AppCompatActivity() {
    private val service = SoapService()
    private lateinit var adapter: CompteAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val solde = findViewById<EditText>(R.id.solde)
        val courant = findViewById<RadioButton>(R.id.courant)
        val recycler = findViewById<RecyclerView>(R.id.recycler)
        adapter = CompteAdapter(emptyList()) { compte ->
            background({ service.deleteCompte(compte.id) }) { ok ->
                toast(if (ok) "Compte ${compte.id} supprime" else "Compte introuvable")
                refresh()
            }
        }
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        findViewById<Button>(R.id.enregistrer).setOnClickListener {
            val montant = solde.text.toString().toDoubleOrNull() ?: return@setOnClickListener toast("Solde invalide")
            val type = if (courant.isChecked) TypeCompte.COURANT else TypeCompte.EPARGNE
            background({ service.createCompte(montant, type) }) { c ->
                toast("Compte ${c.id} cree")
                solde.text.clear()
                refresh()
            }
        }
        findViewById<Button>(R.id.actualiser).setOnClickListener { refresh() }
        refresh()
    }

    private fun refresh() = background({ service.getComptes() }) { adapter.update(it) }

    private fun toast(msg: String) = Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()

    private fun <T> background(work: () -> T, done: (T) -> Unit) = thread {
        try {
            val r = work()
            runOnUiThread { done(r) }
        } catch (e: Exception) {
            runOnUiThread { toast("Erreur SOAP : ${e.message}") }
        }
    }
}
