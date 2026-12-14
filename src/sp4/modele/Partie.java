package sp4.modele;

import java.util.Random;
import sp4.modele.Jeton;
import sp4.modele.Joueur;
import sp4.modele.CelluleDeGrille;
import sp4.modele.PlateauDeJeu;

public class Partie {

    private Joueur joueurRouge;
    private Joueur joueurJaune;
    private PlateauDeJeu plateau;
    private Joueur joueurCourant;
    private Joueur gagnant;
    private String etat;

    public Partie(String nomRouge, String nomJaune, Random hasard) {
        joueurRouge = new Joueur(nomRouge, "rouge");
        joueurJaune = new Joueur(nomJaune, "jaune");
        plateau = new PlateauDeJeu();

        //Tirer au hasard le premier joueur
        if (hasard.nextBoolean()) {
            joueurCourant = joueurRouge;
        } else {
            joueurCourant = joueurJaune;
        }
        //Placer les effets disponibles
        for (int a = 1; a <= 3; a++) {
            int i = hasard.nextInt(5);
            int j = hasard.nextInt(6);
            CelluleDeGrille ca = plateau.getCellule(i, j);
            if (ca.aDesintegrateur() == false) {
                ca.placerDesintegrateur();
            } else {
                a--;
            }
        }
        // Initialiser le gagnant
        gagnant = null;
        //Initialiser l'état de la partie 
        etat = "en cours";
    }

    public PlateauDeJeu getPlateau() {
        return plateau;
    }

    public Joueur getJoueurCourant() {
        return joueurCourant;
    }

    public Joueur getJoueur(String couleur) {
        if (couleur.equals("rouge")) {
            return joueurRouge;
        } else {
            return joueurJaune;
        }
    }

    public String getEtat() {
        if (etat.equals("en cours")) {
            return etat = "en cours";
        }
        if (etat.equals("victoire")) {
            return etat = "victoire";
        } else {
            return etat = "null";
        }
    }

    public Joueur getGagnant() {
        if (gagnant.equals(joueurRouge)) {
            return gagnant = joueurRouge;
        }
        if (gagnant.equals(joueurJaune)) {
            return gagnant = joueurJaune;
        } else {
            return gagnant = null;
        }
    }

    public boolean poserJeton(int colonne) {
        return true;
    }
      public boolean recupererJeton(int ligne, int colonne){
     return false;
    }
    public boolean desintegrerJeton(int ligne, int colonne){
        CelluleDeGrille C = plateau.getCellule(ligne,colonne);
        return false;
    }

}
