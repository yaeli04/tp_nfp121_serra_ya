package question4;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Observable;
import java.util.Observer;
import javax.swing.*;
import question3.CalculatriceModele;
import question4.pileevent.AddEvent;
import question4.pileevent.ClearEvent;
import question4.pileevent.DivEvent;
import question4.pileevent.MulEvent;
import question4.pileevent.PushEvent;
import question4.pileevent.SubEvent;

/* Cette vue observe le modèle, tout comme la VuePile. Il est
 * inutile que update mette à jour la VuePile, mais pour le
 * reste (les boutons à désactiver) oui. */
@SuppressWarnings("deprecation")
public class VueIHMCalculette extends JFrame implements Observer {
  private static final long serialVersionUID = 1697843137178332965L;
  CalculatriceModele modele;
  Controleur contr;
  // Cette vue observe déjà le modèle
  VuePileCalculatrice vuePile;
  private JButton push, add, sub, mul, div, clear;
  private JTextField donnee;
  private JPanel boutons;

  public VueIHMCalculette(CalculatriceModele m, Controleur c) throws HeadlessException {
    super("IHM Calculette Question 4");
    this.contr = c;
    this.modele = m;
    // À FAIRE: s'enregistrer comme observateur. 

    // Ceci est la partie affichage de la pile, elle se branche
    // elle-même sur le modèle passé en paramètre.
    this.vuePile = new VuePileCalculatrice(modele);
    setUpGraphics(); // mise en page

    // à compléter: Gestion des évènements
  }

  private void setUpGraphics() {
    // 1 ligne pour afficher la pile, 1 pour taper, une pour les opérations
    setLayout(new GridLayout(3, 1));
    this.add(vuePile);
    vuePile.setFocusable(true);
    this.donnee = new JTextField(8);
    this.add(donnee);
    donnee.setToolTipText("zone de saisie des nombres");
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
    boutons.setBackground(Color.red);
    this.add(boutons);
  }

  // Le composant devant avoir le focus au démarrage
  public JComponent getInitialFocus() {
    return donnee;
  }

  // quand le modèle notifie, la vue de la pile se met à jour
  // par elle-même, mais il faut activer/désactiver les boutons
  // (qui ne font partie de la VuePile en fonction de ce qu'il
  // y a dans la pile.
  private void update() {
    if (modele.estPleine()) push.setEnabled(false);
    else if (modele.taille() == 0) {
      push.setEnabled(true);
      clear.setEnabled(false);
      add.setEnabled(false);
      sub.setEnabled(false);
      mul.setEnabled(false);
      div.setEnabled(false);

    } else if (modele.taille() == 1) {
      clear.setEnabled(true);
      add.setEnabled(false);
      sub.setEnabled(false);
      mul.setEnabled(false);
      div.setEnabled(false);
    } else if (modele.taille() > 1) {
      push.setEnabled(true);
      add.setEnabled(true);
      sub.setEnabled(true);
      mul.setEnabled(true);
      div.setEnabled(true);
    }
    donnee.setText(""); // Vider la zone de saisie.
  }

  // réaction à la notification, voir update()
  public void update(Observable o, Object arg) {
    update();
  }
}
