package question3;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Observable;
import java.util.Observer;
import javax.swing.*;

@SuppressWarnings("deprecation")
public class VueIHMCalculette extends JFrame implements Observer {

  private static final long serialVersionUID = 1697843137178332965L;

  ICalculatriceModele modele;
  Controleur contr;

  VuePileCalculatrice vuePile;

  private JButton push, add, sub, mul, div, clear;
  private JTextField donnee;
  private JPanel boutons;

  public VueIHMCalculette(ICalculatriceModele m, Controleur c) throws HeadlessException {
    super("IHM Calculette question 3 (test d'évaluation)");
    this.contr = c;
    this.modele = m;
    this.setDefaultCloseOperation(EXIT_ON_CLOSE);

    // ✔ S’enregistrer comme observateur du modèle
    ((Observable) modele).addObserver(this);

    // ✔ Vue de la pile (s’observe elle-même)
    this.vuePile = new VuePileCalculatrice(modele);

    setUpGraphics();

    // ✔ Connexion des actions
    donnee.addActionListener((ActionEvent ae) -> contr.reactToPush(donnee.getText()));
    push.addActionListener((ActionEvent ae) -> contr.reactToPush(donnee.getText()));

    add.addActionListener((ActionEvent ae) -> contr.reactToAdd());
    sub.addActionListener((ActionEvent ae) -> contr.reactToSub());
    mul.addActionListener((ActionEvent ae) -> contr.reactToMul());
    div.addActionListener((ActionEvent ae) -> contr.reactToDiv());
    clear.addActionListener((ActionEvent ae) -> contr.reactToClear());
  }

  private void setUpGraphics() {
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

  public JComponent getInitialFocus() {
    return donnee;
  }

  @Override
  public void update(Observable o, Object arg) {

    int taille = modele.taille();

    // push toujours actif
    push.setEnabled(true);

    // add, sub, mul, div nécessitent au moins 2 éléments
    boolean opPossible = taille >= 2;

    add.setEnabled(opPossible);
    sub.setEnabled(opPossible);
    mul.setEnabled(opPossible);
    div.setEnabled(opPossible);

    // clear actif si la pile n’est pas vide
    clear.setEnabled(!modele.estVide());
  }
}
