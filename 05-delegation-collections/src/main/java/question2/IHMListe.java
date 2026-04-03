package question2;

import java.awt.Dimension;
import javax.swing.*;

public class IHMListe extends JFrame {
  private static final long serialVersionUID = 1L;

  public IHMListe() {
    super("IHM Liste");
    JPanelListe jPanelListe = new JPanelListe(Chapitre2CoreJava2.CHAPITRE2);
    add(jPanelListe);
    // exit application when this window is closed
    this.setDefaultCloseOperation(EXIT_ON_CLOSE);
    pack();
    int wdth = this.getWidth();
    this.setMinimumSize(new Dimension(wdth, 500));
    setVisible(true);
    // Accessibilité: focus sur la zone de texte au départ.
    jPanelListe.getInitialFocus().requestFocus();
  }

  public static void main(String[] args) {
    new IHMListe();
  }
}
