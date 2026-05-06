package question2;

import java.awt.*;
import java.awt.event.*;
import java.util.Observable;
import java.util.Observer;
import java.util.function.Function;
import javax.swing.*;

@SuppressWarnings("deprecation")
public class JPanelListe2 extends JPanel implements Observer {

  private static final long serialVersionUID = 1L;
  private JPanel cmd = new JPanel();
  private JLabel afficheur = new JLabel();
  private JPanel panelSaisie = new JPanel();
  private JLabel labelSaisie = new JLabel("Zone de saise:");
  private JTextField saisie = new JTextField();

  private JPanel panelBoutons = new JPanel();
  private JButton boutonRechercher = new JButton("rechercher");
  private JButton boutonRetirer = new JButton("retirer");

  private CheckboxGroup mode = new CheckboxGroup();
  private Checkbox ordreCroissant = new Checkbox("croissant", mode, false);
  private Checkbox ordreDecroissant = new Checkbox("décroissant", mode, false);

  private JButton boutonOccurrences = new JButton("occurrence");

  private JButton boutonAnnuler = new JButton("annuler");

  private JTextArea textearea = new JTextArea();

  private ModeleTexteHistorique modele;
  private Controleur2 controleur;


  public JPanelListe2(String txt) {

    modele = new ModeleTexteHistorique(txt);
    controleur = new Controleur2(modele, this);
    setUpGraphics(); // mise en page
    modele.addObserver(this);
    textearea.setText(modele.getTexte());


    //    if (liste != null && occurrences != null) {
    //      afficheur.setText(liste.getClass().getName() + " et " +
    // occurrences.getClass().getName());
    //      texte.setText(liste.toString());
    //      texte.setLineWrap(true);
    //    } else {
    //      texte.setText("la classe Chapitre2CoreJava semble incomplète");
    //    }

    boutonRechercher.addActionListener(
        new GenericListener((String s) -> controleur.reactToRechercher(s)));
    // compléter.
ordreCroissant.addItemListener(
    e -> {
        if (ordreCroissant.getState()) {
            controleur.reactToCroissant();
            afficheur.setText("tri croissant effectué");
        }
    }
);

boutonRetirer.addActionListener(
    new GenericListener((String s) -> controleur.reactToRetirer(s))
);

ordreDecroissant.addItemListener(
    e -> {
        if (ordreDecroissant.getState()) {
            controleur.reactToDecroissant();
            afficheur.setText("tri décroissant effectué");
        }
    }
);

boutonOccurrences.addActionListener(
    new GenericListener((String s) -> controleur.reactToOccurrences(s))
);

boutonAnnuler.addActionListener(
    e -> {
        controleur.reactToannuler(); 
    }
);

    this.textearea.setLineWrap(true);
    this.update(modele, null);
  }

  private void setUpGraphics() {
    // Le JTextField et son label dans un même container horizontal, seul le texte
    // sera en mode "fill".
    panelSaisie.setLayout(new GridBagLayout());
    GridBagConstraints clabel = new GridBagConstraints();
    GridBagConstraints csaisie = new GridBagConstraints();
    clabel.gridx = 0;
    clabel.weightx = 0;
    panelSaisie.add(labelSaisie, clabel);
    csaisie.gridx = 1;
    csaisie.weightx = 1;
    csaisie.fill = GridBagConstraints.HORIZONTAL;
    panelSaisie.add(saisie, csaisie);
    labelSaisie.setLabelFor(saisie);
    saisie.setToolTipText("Zone de saisie");

    panelBoutons.setLayout(new FlowLayout(FlowLayout.LEFT));
    panelBoutons.add(boutonRechercher);
    panelBoutons.add(boutonRetirer);
    panelBoutons.add(new JLabel("tri du texte :"));
    panelBoutons.add(ordreCroissant);
    panelBoutons.add(ordreDecroissant);
    panelBoutons.add(boutonOccurrences);
    panelBoutons.add(boutonAnnuler);

    cmd.setLayout(new GridLayout(3, 1));
    afficheur.setFocusable(true); // accessibilité; focusable pour les lecteurs d'écran
    afficheur.setToolTipText("Zone d'affichage des messages");
    cmd.add(afficheur);
    cmd.add(panelSaisie);
    cmd.add(panelBoutons);

    textearea.setToolTipText("Zone d'affichage du texte");
    textearea.setLineWrap(true);
    setLayout(new BorderLayout());
    add(cmd, "North");
    add(textearea, "Center");
  }

  // Le composant devant avoir le focus au démarrage
  public JComponent getInitialFocus() {
    return saisie;
  }

@Override
public void update(Observable o, Object arg) {
    textearea.setText(modele.getTexte());
}


  // Un listener spécialisé qui lit la saisie et affiche dans l'afficheur le message retourné par le
  // contrôleur. Le constructeur prend une Function en paramètre (lambda possible).
  class GenericListener implements ActionListener {
    Function<String, String> f;

    public GenericListener(Function<String, String> f) {
      this.f = f;
    }

    // la fonction f est appelée sur la saisie, et la chaîne retournée est affichée dans l'afficheur
    @Override
    public void actionPerformed(ActionEvent e) {
      String msg = f.apply(saisie.getText());
      afficheur.setText(msg);
    }
  }
}
