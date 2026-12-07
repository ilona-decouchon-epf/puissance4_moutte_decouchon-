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
    
}
