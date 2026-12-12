package sp4.modele;

import java.util.ArrayList;
import sp4.modele.Jeton ;
import sp4.modele.CelluleDeGrille ;
import sp4.modele.Partie ;
import sp4.modele.PlateauDeJeu;

public class Joueur {
    
    private String couleur ;
    private String nom ;
    private ArrayList<Jeton> reserve ;
    private int nombreDesintegrateurs ;
    
    public Joueur (String nom, String couleur){
        //memoriser le nom et la couleur
        this.nom = nom ;
        this.couleur = couleur ;
        
        //créer 24 jeton dans la réserve
        reserve = new ArrayList<>() ;
        for (int i = 0; i <= 24; i++) {
            reserve.add(new Jeton(couleur));
        }
        nombreDesintegrateurs = 0 ;
    }
    public String getNom (){
        return nom ;
    }
    public String getCouleur (){
        return couleur ;
    }
    public int getNombreJetons (){
        return reserve.size() ;
    }
    public Jeton retirerJetonReserve(){
        if (reserve.isEmpty()) { // Empty = vide
            return null;
        }
        else {
            return reserve.remove(reserve.size() - 1);
        }
    }
    public void remettreEnReserve(Jeton jeton) {
        reserve.add(jeton) ;
    }
    public int getNombreDesintegrateurs() {
        return nombreDesintegrateurs ;
    }
    public void gagnerDesintegrateur(){
        nombreDesintegrateurs++ ;
    }
    public void depenserDesintegrateur() {
        if (nombreDesintegrateurs > 0){
            nombreDesintegrateurs-- ;
        }
    }
}
