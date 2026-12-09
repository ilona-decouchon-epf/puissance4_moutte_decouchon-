/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sp4.modele;
import sp4.modele.Joueur;
import sp4.modele.PlateauDeJeu;
import java.util.Random;

public class Partie {
    private Joueur joueurs;
    private PlateauDeJeu plateau;
    private Joueur joueurCourant;
    private Joueur gagnant;
    private String etat;
    
    public Partie(String nomRouge, String nomJaune, Random hasard ){
        this.plateau = plateau;
        Joueur joueurRouge = new Joueur(nomRouge,"Rouge");
        Joueur joueurJaune = new Joueur(nomJaune,"Jaune");
        
        //Tirer au hasard le premier joueur
        if (hasard.nextBoolean()){
            this.joueurCourant = joueurRouge;
        } else {
            this.joueurCourant = joueurJaune;
        }
        //PLacer les effets disponibles
        for (int a=1, a=<3,a++){
            int i = hasard.nextInt(5);
            int j =hasard.nextInt(6);
            CelluleDeGrille ca = plateau.getCellule(i,j);
            if (ca.aDesintegrateur()== false){
                ca.placerDesintegrateur();
            }else{
                
            }
                
            }
        c1.placerDesintegrateur();
        // Initialiser le gagnant
        this.gagnant=null;
        //Initialiser l'état de la partie 
        this.etat = "en cours";
    }
    
    public PlateauDeJeu getPlateau(){
        return plateau;
    }
    
    public Joueur getJoueurCourant(){
        return joueurCourant;
}
    public Joueur getJoueur(){
        if (Joueur == joueurJaune){
            return joueur
        }
    }
    
    public String getEtat(){
        return 
    }
    
}
