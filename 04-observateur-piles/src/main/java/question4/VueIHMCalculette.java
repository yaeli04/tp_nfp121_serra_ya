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

@SuppressWarnings("deprecation")
public class VueIHMCalculette extends JFrame implements Observer {

    private static final long serialVersionUID = 1697843137178332965L;

    CalculatriceModele modele;
    Controleur contr;

    VuePileCalculatrice vuePile;

    private JButton push, add, sub, mul, div, clear;
    private JTextField donnee;
    private JPanel boutons;

    public VueIHMCalculette(CalculatriceModele m, Controleur c) throws HeadlessException {
        super("IHM Calculette Question 4");

        this.contr = c;
        this.modele = m;

        // ✔ S’enregistrer comme observateur du modèle
        ((Observable) modele).addObserver(this);

        // ✔ Vue de la pile (elle s’observe elle-même)
        this.vuePile = new VuePileCalculatrice(modele);

        setUpGraphics();

        // ✔ Gestion des évènements

        // PUSH via entrée clavier
        donnee.addActionListener((ActionEvent ae) -> {
            try {
                int x = Integer.parseInt(donnee.getText());
                contr.reactTo(new PushEvent(x));
            } catch (NumberFormatException ex) {
                // on ignore
            }
        });

        // PUSH via bouton
        push.addActionListener((ActionEvent ae) -> {
            try {
                int x = Integer.parseInt(donnee.getText());
                contr.reactTo(new PushEvent(x));
            } catch (NumberFormatException ex) {
                // on ignore
            }
        });

        add.addActionListener((ActionEvent ae) -> contr.reactTo(new AddEvent()));
        sub.addActionListener((ActionEvent ae) -> contr.reactTo(new SubEvent()));
        mul.addActionListener((ActionEvent ae) -> contr.reactTo(new MulEvent()));
        div.addActionListener((ActionEvent ae) -> contr.reactTo(new DivEvent()));
        clear.addActionListener((ActionEvent ae) -> contr.reactTo(new ClearEvent()));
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

    // ✔ Mise à jour des boutons selon la taille de la pile
    private void updateButtons() {

        if (modele.estPleine()) {
            push.setEnabled(false);
        } else {
            push.setEnabled(true);
        }

        if (modele.taille() == 0) {
            clear.setEnabled(false);
            add.setEnabled(false);
            sub.setEnabled(false);
            mul.setEnabled(false);
            div.setEnabled(false);
        }
        else if (modele.taille() == 1) {
            clear.setEnabled(true);
            add.setEnabled(false);
            sub.setEnabled(false);
            mul.setEnabled(false);
            div.setEnabled(false);
        }
        else { // taille >= 2
            clear.setEnabled(true);
            add.setEnabled(true);
            sub.setEnabled(true);
            mul.setEnabled(true);
            div.setEnabled(true);
        }

        // vider la zone de saisie
        donnee.setText("");
    }

    @Override
    public void update(Observable o, Object arg) {
        updateButtons();
    }
}
