package question2;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JTextArea;

public class JButtonObserver implements ActionListener {

    private String nom;
    private JTextArea contenu;

    public JButtonObserver(String nom, JTextArea contenu) {
        this.nom = nom;
        this.contenu = contenu;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String bouton = e.getActionCommand();
        contenu.append("observateur " + nom + " : clic du bouton " + bouton + "\n");
    }
}
