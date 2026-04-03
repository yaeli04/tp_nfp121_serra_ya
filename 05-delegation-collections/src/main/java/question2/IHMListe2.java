package question2;

import java.awt.Dimension;
import javax.swing.*;

public class IHMListe2 extends JFrame {
  private static final long serialVersionUID = 1L;

  public IHMListe2() {
    super("IHM Liste 2");
    JPanelListe2 jPanelListe = new JPanelListe2(Chapitre2CoreJava2.CHAPITRE2);
    add(jPanelListe);
    setLocation(120, 150);
    this.setDefaultCloseOperation(EXIT_ON_CLOSE);
    pack();
    int wdth = this.getWidth();
    this.setMinimumSize(new Dimension(wdth, 300));
    setVisible(true);
    // Accessibilité: focus sur la zone de texte au départ.
    jPanelListe.getInitialFocus().requestFocus();
  }

  public static void main(String[] args) {
    new IHMListe2();
  }
}
