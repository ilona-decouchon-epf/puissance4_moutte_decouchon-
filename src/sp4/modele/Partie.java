package sp4.modele;

import java.util.Random;
import java.util.ArrayList;
import java.util.Collections;
import sp4.modele.Jeton;
import sp4.modele.Joueur;
import sp4.modele.CelluleDeGrille;
import sp4.modele.PlateauDeJeu;

public class Partie {

    private final Joueur [] joueurs;// final permet simplement de remplacer plateau par un autre objet aprés son initialisation
    private final PlateauDeJeu plateau;
    private Joueur joueurCourant;
    private Joueur gagnant;
    private String etat;

    // CONSTRIUCTEUR
    public Partie(String nomRouge, String nomJaune, Random hasard) {
        joueurs = new Joueur [2];
        
        joueurs[0] = new Joueur(nomRouge,"rouge");
        joueurs[1] = new Joueur(nomJaune,"jaune");
        
        plateau = new PlateauDeJeu();

        //Tirer au hasard le premier joueur
        if (hasard.nextBoolean()) {
            joueurCourant = joueurs[0];
        } else {
            joueurCourant = joueurs[1];
        }
        //Placer les effets disponibles
        
        placerEffets(hasard);
        
        //ACCESSEURS
        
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
            return joueurs[0];
        } else {
            return joueurs[1];
        }
    }

    public String getEtat() {
        return etat;
    }

    public Joueur getGagnant() {
        return gagnant;
    }

    public boolean poserJeton(int colonne) {
        if(!etat.equals("en cours")){
            return false;
        }
        if(colonne < 0 || colonne >= PlateauDeJeu.NB_COLONNES){
            return false;
        }
        if(joueurCourant.getNombreJetons()==0){
            return false;
        }
        int ligne = plateau.trouverLigneDisponible(colonne);
         if(ligne == -1 ){
             return false;
         }
         CelluleDeGrille cellule = plateau.getCellule(ligne, colonne);
         
         Jeton jeton = joueurCourant.retirerJetonReserve();
         
         // Récupérer un désintegrateur
         if(cellule.aDesintegrateur()){
             joueurCourant.gagnerDesintegrateur();
             cellule.retirerDesintegrateur();
         }
         
         //Vérifier le trou noir
         if(cellule.aTrouNoir()){
             cellule.retirerTrouNoir();
             //Le jeton disparait
         }else{
             cellule.placerJeton(jeton);
         }
         terminerTour();
         return true;
    }
    
    //RECUPERER UN JETON
    
    public boolean recupererJeton(int ligne, int colonne){
        if(!etat.equals("en cours")){
            return false;
        }
        CelluleDeGrille cellule = plateau.getCellule(ligne,colonne);
        
        if(!cellule.estOccupee()){
            return false;
        }
        
        //Vérifier la couleur du jeton
        if(!cellule.getJeton().getCouleur().equals(joueurCourant.getCouleur())){
            return false;
        }
        Jeton jeton = plateau.retirerJetonEtTasser(ligne,colonne); 
        joueurCourant.remettreEnReserve(jeton);
        terminerTour();
        
        return true;
    }
    
    //DESINTEGRER UN JETON
    
    public boolean desintegrerJeton(int ligne, int colonne){
        
        if(!etat.equals("en cours")){
            return false;
        }
        if(!plateau.estDansPlateau(ligne, colonne)){
            return false;
        }
        
        if(joueurCourant.getNombreDesintegrateurs()==0){
            return false;
        }
        
        CelluleDeGrille cellule = plateau.getCellule(ligne,colonne);
        
        if(!cellule.estOccupee()){
            return false;
        }
        
        //Vérifier que le jeton appartient à l'adversaire
        if(cellule.getJeton().getCouleur().equals(joueurCourant.getCouleur())){
            return false;
        }
        
        joueurCourant.depenserDesintegrateur();
        
        plateau.retirerJetonEtTasser(ligne,colonne);
        
        terminerTour();
        
        return true;
    }    
    
    //TERMINER LE TOUR
    
    private void terminerTour(){
        boolean rougeAligne = plateau.aAlignement("rouge");
        boolean jauneAligne  = plateau.aAlignement("jaune");
        
        if(rougeAligne && jauneAligne){
            
            //Si les deux joueurs ont un alignement,le joueur qui vient de jouer vient de perdre
            if(joueurCourant == joueurs[0]){
            gagnant = joueurs[1];
            }else{
            gagnant = joueurs[0];
            }
            etat = "victoire";
            return;
        }
        if(rougeAligne){
            gagnant = joueurs[0];
            etat = "victoire";
            return;
        }
        
        if(jauneAligne){
            gagnant = joueurs[1];
            etat = "victoire";
            return;
        }
        
        //Changement de joueur
        if(joueurCourant == joueurs[0]){
            joueurCourant = joueurs[1];
        }else{
            joueurCourant = joueurs[0];
        }
        
        //Vérifier si le prochain joueur peut jouer
        if(!peutJouer(joueurCourant)){
            etat="nulle";
        }
        System.out.println("Etat : " + etat);
        System.out.println("Rouge : " + plateau.aAlignement("rouge"));
        System.out.println("Jaune : " + plateau.aAlignement("jaune"));
    }
    
    //VERIFIER SI UN OUEUR PEUT JOUER
    
    private boolean peutJouer(Joueur joueur){
        //Vérifier si le joueur peut poser un jeton
        
       if(joueur.getNombreJetons()>0){
           
           for(int colonne = 0;colonne<PlateauDeJeu.NB_COLONNES;colonne++){
               if(plateau.trouverLigneDisponible(colonne)!=-1){
                   return true;
               }
           }
       }
       
       //Vérifier la récupération et la désintégration
       for (int ligne = 0; ligne<PlateauDeJeu.NB_LIGNES;ligne++){
           for(int colonne = 0; colonne<PlateauDeJeu.NB_COLONNES;colonne++){
               
               CelluleDeGrille cellule = plateau.getCellule(ligne,colonne);
               if (cellule.estOccupee()){
                   
                   String couleur = cellule.getJeton().getCouleur();
                   
                   if(couleur.equals(joueur.getCouleur())){
                       return true;
                   }
                   if(joueur.getNombreDesintegrateurs()>0){
                       return true;
                   }
               }
           }
       }
       return false;
    }
    
    //PLACER LES EFFETS SPECIAUX
    private void placerEffets(Random hasard){
        ArrayList<Integer>positions = new ArrayList<>();
        //Integer permet de stocker des nombres entiers dans une ArrayList
        
        
        //Ajouter les 42 positions
        for(int i = 0; i < 42; i++){
            positions.add(i);
        }
        
        //Mélanger les posistions
        Collections.shuffle(positions, hasard);
        
        //Placer les 5 trous noirs
        for(int i = 0; i < 5; i++){
            
            int position = positions.get(i);
            
            int ligne = position / 7;
            int colonne = position % 7;
            
            plateau.getCellule(ligne, colonne).placerTrouNoir();
        }
        
        //Placer 2 désintégrateur sur des trous noir
        for(int i = 0; i < 2; i++){
            int position = positions.get(i);
            
            int ligne =position / 7;
            int colonne = position % 7;
            
            plateau.getCellule(ligne,colonne).placerDesintegrateur();
        }
    }
}
