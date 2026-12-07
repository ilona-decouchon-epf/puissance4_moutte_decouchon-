package sp4.modele;
import sp4.modele.Jeton ;
import sp4.modele.Joueur ;

public class CelluleDeGrille {
    private boolean desintegrateur;
    private boolean trouNoir;
    private Jeton jeton ;
    
    // cellule vide
    public CelluleDeGrille() {
        desintegrateur = false ;
        trouNoir = false ;
        jeton = null ;        
    }
    public Jeton getJeton(){
        return jeton ;
    }
    public boolean estOccupee (){
        return jeton != null ;
    }
    public void placerJeton (Jeton jeton){
        this.jeton = jeton ;
    }
    public Jeton retirerJeton(){
        Jeton jetonRetire = jeton; // memoriser le jeton
        jeton = null; // liberer la cellule
        return jetonRetire; //retourner la reference du jeton
    }
    public boolean aTrouNoir() {
        return trouNoir;
    }
    public void placerTrouNoir() {
        trouNoir = true;
    }
    public void retirerTrouNoir() {
        trouNoir = false;
    }
    public boolean aDesintegrateur() {
        return desintegrateur;
    }
    public void placerDesintegrateur() {
        desintegrateur = true;
    }
    public void retirerDesintegrateur() {
        desintegrateur = false;
    }
    
}
