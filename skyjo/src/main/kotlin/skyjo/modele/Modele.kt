package skyjo.modele

import kotlinx.coroutines.runBlocking
import skyjo.serveur.Carte

import skyjo.serveur.Partie
import skyjo.serveur.Serveur
import skyjo.serveur.Partie as ServeurPartie

class Modele {
    private var currentPlayerIndex: Int = 0
    val serveur = Serveur()
    var idJoueur : Int = 0
    var idPartie : Int = 0
    var partie : Partie = Partie(0,"",skyjo.serveur.Carte("",""), skyjo.serveur.Carte("",""),0,
        mutableListOf(skyjo.serveur.Plateau(0, mutableListOf(mutableListOf()))),0)

    fun setPartie(idPartie: Int) {
        this.idPartie = idPartie
    }

    fun setJoueur(idJoueur: Int) {
        this.idJoueur = idJoueur
    }

    fun getJoueurs(): List<Int> {
        var liste = emptyList<Int>()
        runBlocking {
            liste = serveur.getIdJoueurs()
        }
        return liste
    }

    fun getNameJoueur(): String {
        var nomdujoueur = ""
        runBlocking {
            try {
                nomdujoueur = serveur.getNameJoueur(idJoueur)
            } catch (e: Exception) {
                println("Erreur : ${e.message}")
            }
        }
        return nomdujoueur
    }

    fun getIdParties(): List<Int> {
        var liste = emptyList<Int>()
        runBlocking {
            liste = serveur.getIdParties()
        }
        return liste
    }

    fun getStatePartie(): ServeurPartie {
        runBlocking {
            try {
                partie = serveur.getStatePartie(idPartie)
            } catch (e: Exception) {
                println("Erreur : ${e.message}")
            }
        }
        return partie
    }

    fun newJoueur(nom: String): skyjo.serveur.Joueur {
        var joueur = skyjo.serveur.Joueur(0)
        runBlocking {
            try {
                joueur = serveur.newJoueur(nom)
                setJoueur(joueur.idJoueur)
                idJoueur = joueur.idJoueur
            } catch (e: Exception) {
                println("Erreur : ${e.message}")
            }
        }
        return joueur
    }

    fun createNewPartie(nbJoueurs: Int): Int {
        var nouvpart = 0
        runBlocking {
            try {
                nouvpart = serveur.createNewPartie(idJoueur, nbJoueurs)
                setPartie(nouvpart)
                idPartie = nouvpart
            } catch (e: Exception) {
                println("Erreur : ${e.message}")
            }
        }
        return nouvpart
    }

    fun getScorePartie(): List<Int> {
        var liste = emptyList<Int>()
        runBlocking {
            try {
                liste = serveur.getScorePartie(idPartie)
            } catch (e: IllegalArgumentException) {
                println("Erreur : La partie n'est pas finie")
            } catch (e: Exception) {
                println("Erreur : ${e.message}")
            }
        }
        return liste
    }

    fun rejoinspartie(idPartie2: Int,idJoueur2: Int): ServeurPartie {
        var rjpartie: ServeurPartie? = null
        runBlocking {
            try {
                rjpartie = serveur.rejoinsPartie(idPartie2,idJoueur2)
                idPartie = idPartie2
            } catch (e: Exception) {
                println("Erreur : ${e.message}")
            }
        }
        return rjpartie!!
    }

    fun pioche(): skyjo.serveur.Carte {
        var pioche = skyjo.serveur.Carte("", "")
        runBlocking {
            try {
                pioche = serveur.pioche(idPartie, idJoueur)
            } catch (e: Exception) {
                println("Erreur : ${e.message}")
            }
        }
        return pioche
    }

    fun echangePioche(colonneCarteEchangee: Int, ligneCarteEchangee: Int): ServeurPartie {
        var echange: ServeurPartie? = null
        runBlocking {
            try {
                echange = serveur.echangePioche(idPartie, idJoueur, colonneCarteEchangee, ligneCarteEchangee)
            } catch (e: Exception) {
                println("Erreur : ${e.message}")
            }
        }
        return echange!!
    }

    fun defaussePioche(colonneCarteEchangee: Int, ligneCarteEchangee: Int): ServeurPartie {
        var def: ServeurPartie? = null
        runBlocking {
            try {
                def = serveur.defaussePioche(idPartie, idJoueur, colonneCarteEchangee, ligneCarteEchangee)
            } catch (e: Exception) {
                println("Erreur : ${e.message}")
            }
        }
        return def!!
    }

    fun echangeDefausse(colonneCarteEchangee: Int, ligneCarteEchangee: Int): ServeurPartie {
        var ech: ServeurPartie? = null
        runBlocking {
            try {
                ech = serveur.echangeDefausse(idPartie, idJoueur, colonneCarteEchangee, ligneCarteEchangee)
            } catch (e: Exception) {
                println("Erreur : ${e.message}")
            }
        }
        return ech!!
    }

    fun debug(): String {
        var deb = ""
        runBlocking {
            try {
                deb = serveur.debug(idPartie)
            } catch (e: Exception) {
                println("Erreur : ${e.message}")
            }
        }
        return deb
    }


    /*fun afficherValeur(card: Carte): String {
        return card.valeur
    }

    fun retournerCarte(player: Joueur, x: Int, y: Int) {
        player.retournerCarte(x, y)
    }*/

    fun finDePartie(): Boolean {
        var bool = false
        runBlocking {
            if (serveur.getStatePartie(idPartie).etape == "PARTIE_TERMINEE") {
                bool = true
            }
        }
        return bool
    }

    fun getPlateauxAsCartes(): List<List<Carte>> {
        return partie.plateaux.map { plateau ->
            plateau.colonnes.flatten()
        }
    }


//    fun playTurn() {
//        val currentPlayer = players[currentPlayerIndex]
//        println("C'est au tour de ${currentPlayer.nom}")
//
//        runBlocking {
//            try {
//                val drawnCard = serveur.pioche(getIdParties().first(), currentPlayer.idJoueur)
//                println("${currentPlayer.nom} a tiré une carte avec la valeur ${drawnCard.valeur}")
//            } catch (e: Exception) {
//                println("Erreur : ${e.message}")
//            }
//        }
//
//        currentPlayerIndex = (currentPlayerIndex + 1) % players.size
//    }
}