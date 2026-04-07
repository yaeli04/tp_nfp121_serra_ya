package question2;

import java.awt.*;
import javax.swing.*;

public class IHMQuestion2_2 extends JFrame {

  private static final long serialVersionUID = 1L;
  private JButton boutonA = new JButton("A");
  private JButton boutonB = new JButton("B");
  private JButton boutonC = new JButton("C");

  private JTextArea contenu = new JTextArea(30, 80);

  public IHMQuestion2_2() {
    super("IHM Question2_2");
    JPanel enHaut = new JPanel();
    enHaut.add(boutonA);
    enHaut.add(boutonB);
    enHaut.add(boutonC);
    setLayout(new BorderLayout(5, 5));
    add("North", enHaut);
    add("Center", contenu); // contenu sera transmis aux observateurs, voir
    contenu.setToolTipText("Zone d'affichage des messages. Question 2_2.");
    // la description des constructeurs
    setLocation(150, 150);
    pack();
    this.setDefaultCloseOperation(EXIT_ON_CLOSE);
    setVisible(true);
    enHaut.setBackground(Color.magenta);

        // Donner un nom aux boutons (obligatoire pour les tests)
    boutonA.setName("A");
    boutonB.setName("B");
    boutonC.setName("C");

    // Observateurs de clics (JButtonObserver)
    JButtonObserver jbo1 = new JButtonObserver("jbo1", contenu);
    JButtonObserver jbo2 = new JButtonObserver("jbo2", contenu);
    JButtonObserver jbo3 = new JButtonObserver("jbo3", contenu);

    // Observateurs de souris (JMouseObserver)
    JMouseObserver jmo1 = new JMouseObserver("jmo1", contenu);
    JMouseObserver jmo2 = new JMouseObserver("jmo2", contenu);
    JMouseObserver jmo3 = new JMouseObserver("jmo3", contenu);

    // Bouton A : 3 observateurs clic + 1 souris
    boutonA.addActionListener(jbo1);
    boutonA.addActionListener(jbo2);
    boutonA.addActionListener(jbo3);
    boutonA.addMouseListener(jmo1);

    // Bouton B : 2 observateurs clic + 1 souris
    boutonB.addActionListener(jbo1);
    boutonB.addActionListener(jbo2);
    boutonB.addMouseListener(jmo2);

    // Bouton C : 1 observateur clic + 1 souris
    boutonC.addActionListener(jbo1);
    boutonC.addMouseListener(jmo3);
    
  }

  public static void main(String[] args) {
    new IHMQuestion2_2();
  }
}
