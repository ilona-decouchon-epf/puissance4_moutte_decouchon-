package sp4.modele;
import sp4.modele.Joueur;
import sp4.modele.PlateauDeJeu;
import java.util.Random;

public class Partie {
    private Joueur joueurRouge ;
    private Joueur joueurJaune ;
    private PlateauDeJeu plateau ;
    private Joueur joueurCourant ;
    private Joueur gagnant ;
    private String etat ;
    
    public Partie(String nomRouge, String nomJaune, Random hasard ){
        joueurRouge = new Joueur(nomRouge,"rouge");
        joueurJaune = new Joueur(nomJaune,"jaune");
        plateau = new PlateauDeJeu() ;
        
        //Tirer au hasard le premier joueur
        if (hasard.nextBoolean()){
            joueurCourant = joueurRouge;
        } else {
            joueurCourant = joueurJaune;
        }
        //Placer les effets disponibles
        for (int a=1; a<=3; a++){
            int i = hasard.nextInt(5);
            int j =hasard.nextInt(6);
            CelluleDeGrille ca = plateau.getCellule(i,j);
            if (ca.aDesintegrateur()== false){
                ca.placerDesintegrateur();
            }else{
                a--;
            }
        }
        // Initialiser le gagnant
        gagnant=null;
        //Initialiser l'état de la partie 
        etat = "en cours";
    }
    public PlateauDeJeu getPlateau(){
        return plateau;
    }
    public Joueur getJoueurCourant(){
        return joueurCourant;
    }
    public Joueur getJoueur(String couleur){
        if (couleur.equals("rouge") ){
            return joueurRouge ;
        }else if (couleur.equals("jaune")){
            return joueurJaune ;
        }
    }
    public String getEtat(){
        return etat;
    }
    public Joueur getGagnant() {
        return gagnant;
    }
}
