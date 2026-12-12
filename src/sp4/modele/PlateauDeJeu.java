package sp4.modele;

import sp4.modele.Jeton ;
import sp4.modele.Joueur ;
import sp4.modele.CelluleDeGrille ;
import sp4.modele.Partie ;
/**
 *
 * @author moutt
 */
public class PlateauDeJeu {
    public static int NB_LIGNES = 6 ;
    public static int NB_COLONNES = 7 ;
    private CelluleDeGrille[][] cellules ;

    public PlateauDeJeu() {
        cellules = new CelluleDeGrille[NB_LIGNES][NB_COLONNES];
        for (int ligne = 0; ligne < NB_LIGNES; ligne++) {
            for (int colonne = 0 ; colonne < NB_COLONNES ; colonne++) {
                cellules[ligne][colonne] = new CelluleDeGrille() ;
            }
        }
    }
    public boolean estDansPlateau(int ligne, int colonne) {
        return ligne >= 0 && ligne < NB_LIGNES && colonne >= 0 && colonne < NB_COLONNES;
    }
    public CelluleDeGrille getCellule(int ligne, int colonne) {
        if (estDansPlateau(ligne, colonne)) {
            return cellules[ligne][colonne] ;
        }
        return null ;
    }
    public int trouverLigneDisponible(int colonne) {
        if (colonne < 0 || colonne >= NB_COLONNES) {
            return -1;
        }
        for (int ligne = 0; ligne < NB_LIGNES; ligne++) {
            if (!cellules[ligne][colonne].estOccupee()) {
                return ligne;
            }
        }
        return -1;
    }
    private int compterJetons(int ligne, int colonne, int D_ligne, int D_colonne, String couleur) { // D_ligne = déplacement en ligne du jeton
        int compteur = 0;
        while (estDansPlateau(ligne, colonne) && cellules[ligne][colonne].estOccupee() && cellules[ligne][colonne].getJeton().getCouleur().equals(couleur)) {
            compteur++;
            ligne += D_ligne;
            colonne += D_colonne;
        }
    return compteur;
    }
    public boolean aAlignement(String couleur) {
        for (int ligne = 0; ligne < NB_LIGNES; ligne++) {
            for (int colonne = 0; colonne < NB_COLONNES; colonne++) {
                if (!cellules[ligne][colonne].estOccupee()) {
                    continue;
                }
                if (!cellules[ligne][colonne].getJeton().getCouleur().equals(couleur)) {
                    continue;
                }
                // horizontal
                if (compterJetons(ligne, colonne, 0, 1, couleur) >= 4) {
                    return true;
                }
                // vertical
                if (compterJetons(ligne, colonne, 1, 0, couleur) >= 4) {
                    return true;
                }
                // diagonale gauche
                if (compterJetons(ligne, colonne, 1, 1, couleur) >= 4) {
                    return true;
                }
                // diagonale droite
                if (compterJetons(ligne, colonne, 1, -1, couleur) >= 4) {
                    return true;
                }
            }
        }
        return false;
    }
    private Jeton retirerJetonEtTasser(int ligne, int colonne) {
        // on fait tomber le jeton du dessus de celui qu'on a retiré
        Jeton jetonRetire = cellules[ligne][colonne].retirerJeton(); // retirer le jeton
        for (int l = ligne; l < NB_LIGNES - 1; l++) {
            if (cellules[l + 1][colonne].estOccupee()) { // si il y a un jeton sur la ligne du dessus
                Jeton jetonDessus = cellules[l + 1][colonne].retirerJeton(); // on l'enlève
                cellules[l][colonne].placerJeton(jetonDessus);// et on le place en dessous(la ou on a enleve le jeton a la base)
        } else {
            break;
        }
    }
    return jetonRetire;
    }
}
