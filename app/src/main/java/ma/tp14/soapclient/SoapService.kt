package ma.tp14.soapclient

import org.ksoap2.SoapEnvelope
import org.ksoap2.serialization.SoapObject
import org.ksoap2.serialization.SoapPrimitive
import org.ksoap2.serialization.SoapSerializationEnvelope
import org.ksoap2.transport.HttpTransportSE

class SoapService(private val url: String = "http://10.0.2.2:8082/services/ws") {
    private val namespace = "http://ws.soap.tp13.ma/"

    private fun call(method: String, vararg params: Pair<String, Any>): Any? {
        val request = SoapObject(namespace, method)
        params.forEach { (k, v) -> request.addProperty(k, v.toString()) }
        val envelope = SoapSerializationEnvelope(SoapEnvelope.VER11).apply {
            dotNet = false
            setOutputSoapObject(request)
        }
        HttpTransportSE(url).call("", envelope)
        return envelope.bodyIn
    }

    private fun toCompte(o: SoapObject) = Compte(
        id = o.getPropertyAsString("id").toLong(),
        solde = o.getPropertyAsString("solde").toDouble(),
        dateCreation = o.getPropertyAsString("dateCreation").take(10),
        type = TypeCompte.valueOf(o.getPropertyAsString("type"))
    )

    fun getComptes(): List<Compte> {
        val resp = call("getComptes") as SoapObject
        return (0 until resp.propertyCount).mapNotNull { (resp.getProperty(it) as? SoapObject)?.let(::toCompte) }
    }

    fun createCompte(solde: Double, type: TypeCompte): Compte {
        val resp = call("createCompte", "solde" to solde, "type" to type.name) as SoapObject
        return toCompte(resp.getProperty(0) as SoapObject)
    }

    fun deleteCompte(id: Long): Boolean {
        val resp = call("deleteCompte", "id" to id) as SoapObject
        return (resp.getProperty(0) as SoapPrimitive).toString().toBoolean()
    }
}
