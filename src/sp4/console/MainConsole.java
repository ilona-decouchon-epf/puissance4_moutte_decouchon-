package sp4.console;

import java.util.Random;
import java.util.Scanner;

import sp4.modele.CelluleDeGrille;
import sp4.modele.Partie;
import sp4.modele.PlateauDeJeu;

/**
 *
 * @author moutt
 */

public class MainConsole {
    public static void afficherPlateau(PlateauDeJeu plateau) {
    for(int l = PlateauDeJeu.NB_LIGNES - 1 ; l >= 0 ; l--) {
        System.out.print((l + 1) + " ") ;
        for(int c = 0 ; c < PlateauDeJeu.NB_COLONNES ; c++) {
            CelluleDeGrille cellule = plateau.getCellule(l, c) ;
            if(cellule.estOccupee()) {
                if(cellule.getJeton().getCouleur().equals("rouge")) {
                    System.out.print("R ") ;
                } else {
                    System.out.print("J ") ;
                }
            } else {
                System.out.print(". ") ;
            }
        }
        System.out.println() ;
    }
    System.out.println("  1 2 3 4 5 6 7") ;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== SUPER PUISSANCE 4 ===");
        System.out.print("Nom du joueur rouge : ");
        
        String nomRouge = sc.nextLine();
        
        System.out.print("Nom du joueur jaune : ");
        
        String nomJaune = sc.nextLine();
        Partie partie = new Partie(nomRouge, nomJaune, new Random());
        
        while (true) {
            afficherPlateau(partie.getPlateau());
            if ("victoire".equals(partie.getEtat())) {
                System.out.println();
                System.out.println("Victoire de " + partie.getGagnant().getNom()+ " ("+ partie.getGagnant().getCouleur()+ ")");
                break;
            }
            if ("nulle".equals(partie.getEtat())) {
                System.out.println();
                System.out.println("Match nul");
                break;
            }
            System.out.println();
            System.out.println("Tour de "+ partie.getJoueurCourant().getNom()+ " ("+ partie.getJoueurCourant().getCouleur()+ ")");
            System.out.println("Jetons restants : "+ partie.getJoueurCourant().getNombreJetons());

            int colonneChoisie = -1;
            while (true) {
                System.out.print("Choisir une colonne (1 à 7) : ");
                String saisie = sc.nextLine();
                try {
                    colonneChoisie = Integer.parseInt(saisie);
                    if (colonneChoisie >= 1 && colonneChoisie <= 7) {
                        boolean ok = partie.poserJeton(colonneChoisie - 1);
                        if (ok) {
                            break;
                        }
                        System.out.println("Colonne pleine ou coup impossible.");
                    }
                } catch (NumberFormatException e) {
            }
            System.out.println("Saisie invalide.");
        }
        System.out.println();
        }
        sc.close();
    }
    
}

