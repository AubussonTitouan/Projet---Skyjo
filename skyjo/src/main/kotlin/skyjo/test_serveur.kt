package skyjo

import skyjo.serveur.Serveur

suspend fun main() {
    var serv = Serveur()
    var joueur1 : skyjo.serveur.Joueur = serv.newJoueur("essai")
    var joueur2 : skyjo.serveur.Joueur = serv.newJoueur("essai2")
    var idpartie : Int = serv.createNewPartie(joueur1.idJoueur,8)
    println(idpartie)
    println(serv.getStatePartie(idpartie))
    serv.rejoinsPartie(idpartie,joueur2.idJoueur)
    println(serv.getStatePartie(idpartie))
}


//println(modele.getIdParties())
//println(modele.getStatePartie(44))
//println(modele.getScorePartie(44))

//println(serv.getIdJoueurs())
//println(serv.getNameJoueur(7545))

//println(listeJoueur[0].idJoueur)
//println(modele.getNameJoueur(7545))
//println(modele.getIdJoueurs())

//println(modele.newJoueur("testmodelenewjoueur"))
//println(modele.createNewPartie(joueur1.idJoueur,2))
//println(modele.rejoinspartie(idpartie, joueur.idJoueur))
//println(modele.pioche(idpartie, joueur.idJoueur))
//println(modele.echangePioche(idpartie, joueur.idJoueur, 1,1))
//println(modele.defaussePioche(idpartie, joueur.idJoueur, 1, 1))
//println(modele.echangeDefausse(idpartie, joueur.idJoueur, 1, 1))
//println(modele.debug(idpartie))


//var modele = Modele(listeJoueur)
//    println(joueur1.idJoueur)
//    println(joueur2.idJoueur)
//    println(idpartie)
//    serv.rejoinsPartie(idpartie,joueur2.idJoueur)
//    println(serv.getStatePartie(idpartie))
//    println(serv.pioche(idpartie,joueur2.idJoueur))
//    println(serv.getStatePartie(idpartie))
//    val serv = Serveur()
//    println(serv.getIdParties())
//    println(serv.getStatePartie(421))
//    println(serv.getNameJoueur(1718))