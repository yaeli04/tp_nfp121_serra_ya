package question2;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.JTextArea;

public class JMouseObserver implements MouseListener {

    private String nom;
    private JTextArea contenu;

    public JMouseObserver(String nom, JTextArea contenu) {
        this.nom = nom;
        this.contenu = contenu;
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // Le test attend exactement cette phrase :
        contenu.append("observateur " + nom + " : déplacement souris vers " 
                       + e.getComponent().getName() + "\n");
    }

    @Override public void mouseExited(MouseEvent e) {}
    @Override public void mouseClicked(MouseEvent e) {}
    @Override public void mousePressed(MouseEvent e) {}
    @Override public void mouseReleased(MouseEvent e) {}
}
