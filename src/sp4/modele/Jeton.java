package sp4.modele;
import java.util.Scanner;

public class Jeton {
    private String couleur;
    
    //Créer un jeton de la couleur fournie, rouge ou jaune.
    public Jeton (String couleur){
        this.couleur=couleur;
    }
    
    public String getCouleur(){
        return couleur;
    }

    
    
}
