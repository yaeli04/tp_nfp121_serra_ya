package question2;

import java.awt.*;
import javax.swing.*;

public class IHMQuestion2_1 extends JFrame {

    private static final long serialVersionUID = 1L;

    private JButton boutonA = new JButton("A");
    private JButton boutonB = new JButton("B");
    private JButton boutonC = new JButton("C");

    private JTextArea contenu = new JTextArea(30, 80);

    public IHMQuestion2_1() {
        super("IHM Question2_1");

        // ⭐ OBLIGATOIRE pour les tests
        boutonA.setName("A");
        boutonB.setName("B");
        boutonC.setName("C");

        JPanel enHaut = new JPanel();
        enHaut.add(boutonA);
        enHaut.add(boutonB);
        enHaut.add(boutonC);

        setLayout(new BorderLayout(5, 5));
        add("North", enHaut);
        add("Center", contenu);

        contenu.setToolTipText("Zone d'affichage des messages. Question 2_1.");
        enHaut.setBackground(Color.blue);

        setLocation(100, 100);
        pack();
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);

        // ⭐ Observateurs
        JButtonObserver jbo1 = new JButtonObserver("jbo1", contenu);
        JButtonObserver jbo2 = new JButtonObserver("jbo2", contenu);
        JButtonObserver jbo3 = new JButtonObserver("jbo3", contenu);

        // Bouton A : 3 observateurs
        boutonA.addActionListener(jbo1);
        boutonA.addActionListener(jbo2);
        boutonA.addActionListener(jbo3);

        // Bouton B : 2 observateurs
        boutonB.addActionListener(jbo1);
        boutonB.addActionListener(jbo2);

        // Bouton C : 1 observateur
        boutonC.addActionListener(jbo1);
    }

    public static void main(String[] args) {
        new IHMQuestion2_1();
    }
}
