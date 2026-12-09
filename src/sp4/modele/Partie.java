/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sp4.modele;
import sp4.modele.joueur;
import sp4.modele.PlateauDeJeu;

public class Partie {
    private [] Joueur;
    private plateauDeJeu plateau;
    private Joueur joueurCourant;
    private Joueur gagnant;
    private String etat;
    
    public Partir(String nomRouge, String nomJaune, Random hasard ){
        this.plateau=new plateau;
        this.joueurRouge=new Joueur(nomRouge,"Rouge");
        this.joueurJaune= new Joueur(nomJaune,"nomJaue");
        
        //Tirer au hasard le premier joueur
        if (hasard.nextBoolean()){
            this.joueurActuel = joueurRouge;
        } else {
            this.joueurActuel = joueurJaune;
        }
        //PLacer les effets disponibles
        this.plateau.placerEffets(hasard);
        // Initialiser le gagnant
        this.gagnant=null;
        //Initialiser l'état de la partie 
        this.etat = "en cours",
        
    }
    
}
