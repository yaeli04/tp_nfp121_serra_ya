package question2;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.JTextArea;

/**
 * Décrivez votre classe JButtonObserver ici.
 *
 * @author (votre nom)
 * @version (un numéro de version ou une date)
 */
public class JMouseObserver  { // à compléter
  private String nom;
  private JTextArea contenu;

  /** Constructeur d'objets de classe JButtonObserver */
  public JMouseObserver(String nom, JTextArea contenu) {
    this.nom = nom;
    this.contenu = contenu;
  }

  public void mouseClicked(MouseEvent e) {}

  /**
   * affichage d'un message dans la zone de texte ce message est de la forme observateur this.nom :
   * souris entrée en (X,Y) exemple : observateur jmo1 : souris entrée en (15,20)
   */
  public void mouseEntered(MouseEvent e) {
    // à compléter.
    String message = "";
    contenu.append(message + "\n"); 
  }

  public void mouseExited(MouseEvent e) {}

  public void mousePressed(MouseEvent e) {}

  public void mouseReleased(MouseEvent e) {}
}
