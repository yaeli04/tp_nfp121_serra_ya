package question2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.*;
import javax.swing.*;

public class JPanelAnalyse {
  JFrame f;

  JPanelAnalyse(JFrame f) {
    this.f = f;
  }

  public void testStructure(String msg) {
    Container panel = f.getContentPane();
    Component[] components = panel.getComponents();
    assertEquals(components.length, 1, msg + " (");

    // // la bonne IHM
    assertTrue(components[0] instanceof JPanel, msg + " (jpanel)");
    Component[] subComponents = ((JPanel) components[0]).getComponents();

    assertTrue(subComponents[0] instanceof JPanel, msg + " (cmd)"); // cmd
    assertTrue(subComponents[1] instanceof JTextArea, msg + " (textarea)"); // texte

    Component[] subSubComponents = ((JPanel) subComponents[0]).getComponents();
    assertTrue(subSubComponents[0] instanceof JLabel, msg + " (afficheur)"); // afficheur
    assertTrue(subSubComponents[1] instanceof JPanel, msg + " (saisie)"); // panelsaisie
    assertTrue(subSubComponents[2] instanceof JPanel, msg + " (boutons)"); // boutons

    Component[] subSubSubComponents = ((JPanel) subSubComponents[1]).getComponents();
    assertTrue(subSubSubComponents[0] instanceof JLabel, msg + " (labelsaisie)");
    assertTrue(subSubSubComponents[1] instanceof JTextField, msg + " (saisie)");

    Component[] boutons = ((JPanel) subSubComponents[2]).getComponents();
    assertTrue(boutons[0] instanceof JButton, msg + " (boutonRechercher)"); // boutonRechercher
    assertTrue(boutons[1] instanceof JButton, msg + " (boutonRetirer)"); // boutonRetirer
    assertTrue(
        boutons[2] instanceof JLabel, msg + " (label tri du texte)"); // le label " (tri du texte:"
    assertTrue(boutons[3] instanceof Checkbox, msg + " (croissant)"); // croissant
    assertTrue(boutons[4] instanceof Checkbox, msg + " (decroissant)"); // decroissant
  }

  public JPanel getRootJPanel() {
    Container panel = f.getContentPane();
    assertTrue(panel instanceof JPanel);
    return (JPanel) panel;
  }

  public Component[] getSubComponents() {
    Component[] components = ((JPanel) getRootJPanel().getComponents()[0]).getComponents();
    return components;
  }

  public JTextArea getTextArea() {
    return (JTextArea) getSubComponents()[1];
  }

  public JPanel getCmd() {
    return (JPanel) getSubComponents()[0];
  }

  public JLabel getAfficheur() {
    return (JLabel) getCmd().getComponents()[0];
  }

  public JPanel getJPanelSaisie() {
    return (JPanel) getCmd().getComponents()[1];
  }

  public JPanel getBoutons() {
    return (JPanel) getCmd().getComponents()[2];
  }

  public JLabel getLabelSaisie() {
    return (JLabel) getJPanelSaisie().getComponents()[0];
  }

  public JTextField getSaisie() {
    return (JTextField) getJPanelSaisie().getComponents()[1];
  }

  public JButton getBoutonChercher() {
    return (JButton) getBoutons().getComponents()[0];
  }

  public JButton getBoutonRetirer() {
    return (JButton) getBoutons().getComponents()[1];
  }

  public Checkbox getBoutonCroissant() {
    return (Checkbox) getBoutons().getComponents()[3];
  }

  public Checkbox getBoutonDecroissant() {
    return (Checkbox) getBoutons().getComponents()[4];
  }

  public JButton getBoutonOccurrences() {
    return (JButton) getBoutons().getComponents()[5];
  }

  // Seulement pour la JPanelListe2
  public JButton getBoutonAnnuler() {
    return (JButton) getBoutons().getComponents()[6];
  }
}
