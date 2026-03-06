package skyjo.serveur

import io.ktor.client.*
import io.ktor.client.engine.cio.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import kotlinx.serialization.Serializable
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json

@Serializable
data class JoueurResponse(val idJoueurs: List<Int>)

@Serializable
data class Joueur(var idJoueur: Int)

@Serializable
data class Joueurnom(var nom : String)

@Serializable
data class PartieResponse(val idParties: List<Int>)

@Serializable
data class Carte(
    val valeur: String,
    val couleur: String
)

@Serializable
data class Plateau(
    val idJoueur: Int,
    val colonnes: MutableList<MutableList<Carte>>
)

@Serializable
data class Partie(
    val nbJoueursMax: Int,
    val etape: String,
    val carteSommetDefausse: Carte,
    val cartePiochee: Carte? = null,
    val indexJoueurCourant: Int,
    val plateaux: MutableList<Plateau>,
    val indexJoueurTerminant: Int
)

@Serializable
data class CartePiocheeResponse(val cartePiochee: Carte)

@Serializable
data class ScorePartieResponse(val score: List<Int>)

@Serializable
data class NouvellePartieResponse(val idNouvellePartie: Int)

class Serveur {
    private val client = HttpClient(CIO)
    private val json = Json { ignoreUnknownKeys = true }
    var ip = "172.26.82.13" // 172.26.82.18, 172.26.82.13, 172.26.82.23

    suspend fun getIdJoueurs(): List<Int> {
        val response: HttpResponse = client.get("http://${ip}/joueur")
        when (response.status) {
            HttpStatusCode.OK -> {
                val body: String = response.bodyAsText()
                val joueurResponse: JoueurResponse = json.decodeFromString(body)
                return joueurResponse.idJoueurs
            }
        }
        return listOf()
    }

    suspend fun getNameJoueur(idJoueur: Int): String {
        val response: HttpResponse = client.get("http://${ip}/joueur/$idJoueur")
        when (response.status) {
            HttpStatusCode.OK -> {
                val body: String = response.bodyAsText()
                val joueur: Joueurnom = json.decodeFromString(body)
                return joueur.nom
            }

            HttpStatusCode.BadRequest -> throw IllegalArgumentException(HttpStatusCode.BadRequest.description)
            HttpStatusCode.NotFound -> throw IllegalArgumentException(HttpStatusCode.NotFound.description)
        }
        return "Erreur imprévue"
    }

    suspend fun newJoueur(nom: String) : Joueur {
        val response: HttpResponse = client.get("http://${ip}/joueur/nouveau/$nom")
        when (response.status) {
            HttpStatusCode.Created -> {
                val body: String = response.bodyAsText()
                val idJoueur : Int = json.decodeFromString<Joueur>(body).idJoueur
                val nouvelleJoueurResponse = Joueur(idJoueur)
                return nouvelleJoueurResponse
            }
            HttpStatusCode.BadRequest -> throw IllegalArgumentException(HttpStatusCode.BadRequest.description)
        }
        return Joueur(0)
    }

    suspend fun getIdParties(): List<Int> {
        val response: HttpResponse = client.get("http://${ip}/partie")
        when (response.status) {
            HttpStatusCode.OK -> {
                val body: String = response.bodyAsText()
                val partieResponse: PartieResponse = json.decodeFromString(body)
                return partieResponse.idParties
            }
        }
        return listOf()
    }

    /*suspend fun getStatePartie(idPartie: Int): Partie {
        val response: HttpResponse = client.get("http://${ip}/partie/$idPartie")
        val body: String = response.bodyAsText()
        val statePartie : Partie = json.decodeFromString(body)
        when (response.status) {
            HttpStatusCode.OK -> {
                return statePartie
            }

            HttpStatusCode.BadRequest -> throw IllegalArgumentException(HttpStatusCode.BadRequest.description)
            HttpStatusCode.NotFound -> throw IllegalArgumentException(HttpStatusCode.NotFound.description)
        }
        println("statePartie")
        println(statePartie)
        return statePartie
    }*/

    suspend fun getStatePartie(idPartie: Int): Partie {
        val response: HttpResponse = client.get("http://${ip}/partie/$idPartie")
        val body: String = response.bodyAsText()
        println("JSON reçu : $body") // Ajoutez cette ligne pour déboguer
        val statePartie: Partie = json.decodeFromString(body)
        return when (response.status) {
            HttpStatusCode.OK -> statePartie
            HttpStatusCode.BadRequest -> throw IllegalArgumentException(HttpStatusCode.BadRequest.description)
            HttpStatusCode.NotFound -> throw IllegalArgumentException(HttpStatusCode.NotFound.description)
            else -> throw Exception("Unexpected error: ${response.status}")
        }
    }


    suspend fun getScorePartie(idPartie: Int): List<Int> {
        val response: HttpResponse = client.get("http://${ip}/partie/$idPartie/score")
        when (response.status) {
            HttpStatusCode.OK -> {
                val body: String = response.bodyAsText()
                val scoreResponse: ScorePartieResponse = json.decodeFromString(body)
                return scoreResponse.score
            }

            HttpStatusCode.BadRequest -> throw IllegalArgumentException(HttpStatusCode.BadRequest.description)
            HttpStatusCode.MethodNotAllowed -> throw IllegalArgumentException(HttpStatusCode.MethodNotAllowed.description)
            HttpStatusCode.NotFound -> throw IllegalArgumentException(HttpStatusCode.NotFound.description)
        }
        return listOf()
    }

    suspend fun createNewPartie(idJoueur: Int, nbJoueurs: Int): Int {
        val response: HttpResponse = client.get("http://${ip}/partie/nouvelle/$idJoueur/$nbJoueurs")
        val body: String = response.bodyAsText()
        val nouvellePartieResponse: NouvellePartieResponse = json.decodeFromString(body)
        when (response.status) {
            HttpStatusCode.OK -> {
                return nouvellePartieResponse.idNouvellePartie
            }

            HttpStatusCode.BadRequest -> throw IllegalArgumentException(HttpStatusCode.BadRequest.description)
            HttpStatusCode.NotAcceptable -> throw IllegalArgumentException(HttpStatusCode.NotAcceptable.description)
            HttpStatusCode.NotFound -> throw IllegalArgumentException(HttpStatusCode.NotFound.description)
        }
        return nouvellePartieResponse.idNouvellePartie
    }


    suspend fun rejoinsPartie(idPartie: Int, idJoueur: Int): Partie {
        val response: HttpResponse = client.get("http://${ip}/partie/$idPartie/$idJoueur/rejoint")
        val body: String = response.bodyAsText()
        val statePartie : Partie = json.decodeFromString(body)
        when(response.status) {
            HttpStatusCode.OK -> {
                return statePartie
            }
            HttpStatusCode.BadRequest -> throw IllegalArgumentException(HttpStatusCode.BadRequest.description)
            HttpStatusCode.NotFound -> throw IllegalArgumentException(HttpStatusCode.NotFound.description)
            HttpStatusCode.MethodNotAllowed -> throw IllegalArgumentException(HttpStatusCode.MethodNotAllowed.description)
            HttpStatusCode.Conflict -> throw IllegalArgumentException(HttpStatusCode.Conflict.description)

        }
        return statePartie

    }

    suspend fun pioche(idPartie: Int, idJoueur: Int): Carte {
        val response: HttpResponse = client.get("http://${ip}/partie/$idPartie/$idJoueur/pioche")
        val body: String = response.bodyAsText()
        when(response.status) {
            HttpStatusCode.OK -> {
                val cartePiocheeResponse: CartePiocheeResponse = json.decodeFromString(body)
                return cartePiocheeResponse.cartePiochee
            }
            HttpStatusCode.BadRequest -> throw IllegalArgumentException(HttpStatusCode.BadRequest.description)
            HttpStatusCode.NotAcceptable -> throw IllegalArgumentException(HttpStatusCode.NotAcceptable.description)
            HttpStatusCode.NotFound -> throw IllegalArgumentException(HttpStatusCode.NotFound.description)
            HttpStatusCode.MethodNotAllowed -> throw IllegalArgumentException(HttpStatusCode.MethodNotAllowed.description)
            HttpStatusCode.Conflict -> throw IllegalArgumentException(HttpStatusCode.Conflict.description)
        }
        return Carte("_","")
    }

    suspend fun echangePioche(idPartie: Int, idJoueur: Int, colonneCarteEchangee: Int, ligneCarteEchangee: Int): Partie {
        val response: HttpResponse = client.get("http://${ip}/partie/$idPartie/$idJoueur/echangepioche/$colonneCarteEchangee/$ligneCarteEchangee")
        val body: String = response.bodyAsText()
        val statePartie : Partie = json.decodeFromString(body)
        when(response.status) {
            HttpStatusCode.OK -> {
                return statePartie
            }
            HttpStatusCode.BadRequest -> throw IllegalArgumentException(HttpStatusCode.BadRequest.description)
            HttpStatusCode.NotAcceptable -> throw IllegalArgumentException(HttpStatusCode.NotAcceptable.description)
            HttpStatusCode.NotFound -> throw IllegalArgumentException(HttpStatusCode.NotFound.description)
            HttpStatusCode.MethodNotAllowed -> throw IllegalArgumentException(HttpStatusCode.MethodNotAllowed.description)
            HttpStatusCode.Conflict -> throw IllegalArgumentException(HttpStatusCode.Conflict.description)
        }
        return statePartie
    }

    suspend fun defaussePioche(idPartie: Int, idJoueur: Int, colonneCarteRetournee: Int, ligneCarteRetournee: Int): Partie {
        val response: HttpResponse = client.get("http://${ip}/partie/$idPartie/$idJoueur/defaussepioche/$colonneCarteRetournee/$ligneCarteRetournee")
        val body: String = response.bodyAsText()
        val statePartie : Partie = json.decodeFromString(body)
        when(response.status) {
            HttpStatusCode.OK -> {
                return statePartie
            }
            HttpStatusCode.BadRequest -> throw IllegalArgumentException(HttpStatusCode.BadRequest.description)
            HttpStatusCode.NotAcceptable -> throw IllegalArgumentException(HttpStatusCode.NotAcceptable.description)
            HttpStatusCode.NotFound -> throw IllegalArgumentException(HttpStatusCode.NotFound.description)
            HttpStatusCode.Unauthorized -> throw IllegalArgumentException(HttpStatusCode.Unauthorized.description)
            HttpStatusCode.MethodNotAllowed -> throw IllegalArgumentException(HttpStatusCode.MethodNotAllowed.description)
        }
        return statePartie
    }

    suspend fun echangeDefausse(idPartie: Int, idJoueur: Int, colonneCarteEchangee: Int, ligneCarteEchangee: Int): Partie {
        val response: HttpResponse = client.get("http://${ip}/partie/$idPartie/$idJoueur/echangedefausse/$colonneCarteEchangee/$ligneCarteEchangee")
        val body: String = response.bodyAsText()
        val statePartie : Partie = json.decodeFromString(body)
        when(response.status) {
            HttpStatusCode.OK -> {
                return statePartie
            }
            HttpStatusCode.BadRequest -> throw IllegalArgumentException(HttpStatusCode.BadRequest.description)
            HttpStatusCode.NotAcceptable -> throw IllegalArgumentException(HttpStatusCode.NotAcceptable.description)
            HttpStatusCode.NotFound -> throw IllegalArgumentException(HttpStatusCode.NotFound.description)
            HttpStatusCode.MethodNotAllowed -> throw IllegalArgumentException(HttpStatusCode.MethodNotAllowed.description)
            HttpStatusCode.Conflict -> throw IllegalArgumentException(HttpStatusCode.Conflict.description)
        }
        return statePartie
    }

    suspend fun debug(idPartie: Int): String {
        val response : HttpResponse = client.get("http://${ip}/partie/$idPartie/debug")
        when(response.status) {
            HttpStatusCode.OK -> {
                return "DEBUG MODE ON"
            }
            HttpStatusCode.BadRequest -> throw IllegalArgumentException(HttpStatusCode.BadRequest.description)
            HttpStatusCode.NotAcceptable -> throw IllegalArgumentException(HttpStatusCode.NotAcceptable.description)
            HttpStatusCode.NotFound -> throw IllegalArgumentException(HttpStatusCode.NotFound.description)
        }
        return "ECHEC"
    }
}