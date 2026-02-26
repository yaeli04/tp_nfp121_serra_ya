package question3;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Observable;
import java.util.Observer;
import javax.swing.*;

/* Cette vue observe le modèle, tout comme la VuePile. Il est
 * inutile que update mette à jour la VuePile, mais pour le
 * reste (les boutons à désactiver) oui. */
@SuppressWarnings("deprecation")
public class VueIHMCalculette extends JFrame implements Observer {
  private static final long serialVersionUID = 1697843137178332965L;
  ICalculatriceModele modele;
  Controleur contr;
  // Cette vue observe déjà le modèle
  VuePileCalculatrice vuePile;
  private JButton push, add, sub, mul, div, clear;
  private JTextField donnee;
  private JPanel boutons;

  public VueIHMCalculette(ICalculatriceModele m, Controleur c) throws HeadlessException {
    super("IHM Calculette question 3 (test d'évaluation)");
    this.contr = c;
    this.modele = m;
    this.setDefaultCloseOperation(EXIT_ON_CLOSE);

    // À FAIRE: s'enregistrer comme observateur

    // Ceci est la partie affichage de la pile, elle se branche elle-même sur le modèle
    // passé en paramètre.
    this.vuePile = new VuePileCalculatrice(modele);
    setUpGraphics(); // mise en page
    // branchement des requêtes au contrôleur, appuie sur entrée dans la zone de texte = push
    donnee.addActionListener((ActionEvent ae) -> contr.reactToPush(donnee.getText()));
    push.addActionListener((ActionEvent ae) -> contr.reactToPush(donnee.getText()));
    // à compléter 
  }

  private void setUpGraphics() {
    // 1 ligne pour afficher la pile, 1 pour taper, une pour les opérations
    setLayout(new GridLayout(3, 1));
    this.add(vuePile);
    vuePile.setFocusable(true);
    this.donnee = new JTextField(8);
    donnee.setToolTipText("zone de saisie des nombres");
    this.add(donnee);
    this.push = new JButton("push");
    this.add = new JButton("+");
    this.sub = new JButton("-");
    this.mul = new JButton("*");
    this.div = new JButton("/");
    this.clear = new JButton("[]");
    clear.setToolTipText("clear");
    boutons = new JPanel();
    boutons.setLayout(new FlowLayout());
    boutons.add(push);
    boutons.add(add);
    boutons.add(sub);
    boutons.add(mul);
    boutons.add(div);
    boutons.add(clear);
    clear.setToolTipText("clear");
    boutons.setBackground(Color.red);
    this.add(boutons);
  }

  // Le composant devant avoir le focus au démarrage
  public JComponent getInitialFocus() {
    return donnee;
  }


  // À FAIRE: réaction à la notification
  // quand le modèle notifie, la vue de la pile se met à jour
  // par elle-même, mais il faut activer/désactiver les boutons
  // (qui ne font partie de la VuePile en fonction de ce qu'il
  // y a dans la pile.
  public void update(Observable o, Object arg) {
    // à compléter 
  }
}
