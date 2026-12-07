/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sp4.modele;
import java.util.Scanner;


public class Jeton {
    private String couleur;
    
    //Créer un jeton de la couleur fournie, rouge ou jaune.
    public void Jeton (String couleur){
        
        Scanner scanner = new Scanner(System.in);//PErmet de récupérer la saisie de l'uttiliateur
     
        do{
            System.out.println("choissisez une couleur : rouge ou jaune");
            couleur = scanner.nextLine();//récupérer le texte
            
        }while (!couleur.equalsIgnoreCase("rouge")//while force l'uttilisateur a saisir une couleur valide
            &&!couleur.equalsIgnoreCase("jaune"));//equalsIgnoreCase() compare les textes sans tenir compte des majuscule/minuscule
        System.out.println("Vous avez choisi:" + couleur);
                 
       
        
    }
    
    
}
