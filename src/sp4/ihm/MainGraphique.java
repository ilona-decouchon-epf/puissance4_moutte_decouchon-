package sp4.ihm;

/**
 *
 * @author moutt
 */
import javax.swing.SwingUtilities;

public class MainGraphique {
    
    public static void main(String[] args) {

        System.out.println(CelluleGraphique.class.getResource("/images/celluleVide.png"));
        javax.swing.SwingUtilities.invokeLater(() -> {
        new FenetreJeu().setVisible(true);
    });
    }}