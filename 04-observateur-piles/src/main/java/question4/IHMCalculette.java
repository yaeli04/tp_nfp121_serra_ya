package question4;

import javax.swing.*;
import question3.CalculatriceModele;

public class IHMCalculette {
  public JFrame frame;

  public IHMCalculette() {
    CalculatriceModele modele = new CalculatriceModele(new question3.tp3.Pile2<Integer>(5));
    Controleur control = new Controleur(modele);
    VueIHMCalculette win = new VueIHMCalculette(modele, control);
    win.setLocation(200, 200);
    win.setSize(300, 200);
    ;
    this.frame = win;
    win.pack();
    win.setVisible(true);
    win.getInitialFocus().requestFocus();
  }

  public static void main(String[] args) {
    new IHMCalculette();
  }
}
