package question2;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
// import org.apache.bcel.generic.ISHL;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class IHMListeTest {

  private JFrame frame;
  private Robot robot;
  private JPanel rootPanel;
  private JTextArea textarea;
  private JPanel cmdPanel;
  private JLabel labelafficheur;
  private JPanel panelsaisie;
  private JPanel panelboutons;
  private JLabel labelsaisie;
  private JTextField textsaisie;

  private JPanelAnalyse f;

  // Vérifier que la structure ne change pas: que les composants sont les mêmes tout le temps?
  // pour ça: mémoriser toutes les somposantes before each,
  // after each; vérifier qu'ils sont tous ==.

  @BeforeEach
  public void setUp() throws java.lang.Exception {
    frame = new IHMListe();
    frame.pack();
    // exit application when this window is closed
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setVisible(true);
    while (!(frame.isShowing())) {}
    frame.setAlwaysOnTop(true);
    frame.setLocation(100, 100);
    f = new JPanelAnalyse(frame);
    f.testStructure(
        "La structure des composants graphiques a été modifiée par rapport au squelette du programme?!");
    storeComponents();
    robot = new Robot();
    robot.delay(100);
  }

  /**
   * Supprime les engagements
   *
   * <p>Méthode appelée après chaque appel de méthode de test.
   */
  @AfterEach
  public void tearDown() { // throws java.lang.Exception
    f.testStructure(
        "La structure des composants graphiques a changé pendant l'exécution du test?!");
    compareComponents("Un composant graphique a été remplacé?!");
    frame.dispose();
  }

  private void storeComponents() {
    rootPanel = f.getRootJPanel();
    textarea = f.getTextArea();
    cmdPanel = f.getCmd();
    labelafficheur = f.getAfficheur();
    panelsaisie = f.getJPanelSaisie();
    panelboutons = f.getBoutons();
    labelsaisie = f.getLabelSaisie();
    textsaisie = f.getSaisie();
  }

  // À la fin d'un test, on vérifie que les composant graphiques n'ont
  // pas été remplacés par d'autres.
  private void compareComponents(String msg) {
    assertTrue(rootPanel == f.getRootJPanel(), msg + " (rootPanel))");
    assertTrue(textarea == f.getTextArea(), msg + " (textarea)");
    assertTrue(cmdPanel == f.getCmd(), msg + " (cmdPanel)");
    assertTrue(labelafficheur == f.getAfficheur(), msg + " (labelafficheur)");
    assertTrue(panelsaisie == f.getJPanelSaisie(), msg + " (panelsaisie)");
    assertTrue(panelboutons == f.getBoutons(), msg + " (panelboutons)");
    assertTrue(labelsaisie == f.getLabelSaisie(), msg + " (labelsaisie)");
    assertTrue(textsaisie == f.getSaisie(), msg + " (textsaisie)");
  }

  @Test
  public void test_IHMListe_rechercher() {
    JTextField saisie = f.getSaisie();
    JButton button = f.getBoutonChercher();
    JLabel aff = f.getAfficheur();
    // Rechercher("Java");
    saisie.setText("Java");
    button.doClick();
    assertTrue(aff.getText().endsWith("true"), "\"Java\" doit être présent !!!");

    // Rechercher("Java2");
    saisie.setText("Java2");
    button.doClick();
    assertTrue(aff.getText().endsWith("false"), "\"Java2\" doit être absent !!!");
  }

  @Test
  public void test_IHM_occurrence() {

    // Rechercher("Java");
    JTextField saisie = f.getSaisie();
    saisie.setText("you");

    JButton button = ((JButton) f.getBoutonOccurrences());
    button.doClick();

    JLabel aff = f.getAfficheur();
    Scanner sc = new Scanner(aff.getText());
    assertEquals("-->", sc.next(), "--> est attendu ???");

    try {
      int leNombre = sc.nextInt();
      assertEquals(36, leNombre, " Nombre d'occurrences de you est-il erroné ???");
    } catch (InputMismatchException ime) {
      fail("--> N, N : un entier est attendu ???");
    }
  }

  @Test
  public void test_IHMListe_retirer() {
    JLabel aff = f.getAfficheur();
    JButton retirer = f.getBoutonRetirer();
    JButton chercher = f.getBoutonChercher();

    f.getSaisie().setText("you");
    clickOn(retirer);

    assertTrue(aff.getText().endsWith("true"), "\"you\" doit être présent, pour ce test");

    f.getSaisie().setText("you");
    clickOn(chercher);
    assertTrue(f.getAfficheur().getText().endsWith("false"), "retrait est-il inopérant ??? ");

    clickOn(retirer);
    assertTrue(f.getAfficheur().getText().endsWith("false"));
  }

  @Test
  public void test_IHMListe_retirer_et_occurrence() {
    JButton rechercher = f.getBoutonChercher();
    JButton retirer = f.getBoutonRetirer();
    JButton occurrence = f.getBoutonOccurrences();

    JTextField saisie = f.getSaisie();
    saisie.setText("lin");

    retirer.doClick();
    robot.delay(300);

    JLabel aff = f.getAfficheur();
    assertTrue(
        aff.getText().endsWith("true"),
        " ce qui commence par \"lin\" doit être présent, pour ce test");

    saisie.setText("linked");

    rechercher.doClick();
    robot.delay(300);

    assertTrue(aff.getText().endsWith("false"), "retrait est-il inopérant ??? ");

    retirer.doClick();
    robot.delay(300);
    assertTrue(aff.getText().endsWith("false"));

    saisie.setText("linked");
    occurrence.doClick();
    robot.delay(300);

    Scanner sc = new Scanner(aff.getText());
    assertEquals("-->", sc.next(), "--> est attendu ???");
    try {
      int result = sc.nextInt();
      assertTrue(
          result == 0, " Nombre d'occurrence de linked est-il erroné ??? (0 après un retrait)");
    } catch (java.util.InputMismatchException e) {
      fail("L'affichage du nombre d'occurrence doit être de 0 après un retrait effectif");
    }
  }

  // extrait de http://www.hazirkod.com/hazirkodv.asp?KID=1425
  public static void typeLine(String s, Robot robot, boolean enter) throws Exception {
    char[] array = s.toCharArray();
    for (int i = 0; i < array.length; i++) {

      if (array[i] >= 'a' && array[i] <= 'z') {
        robot.keyPress((int) array[i] - (int) 'a' + 65);
        robot.delay(60);
        robot.keyRelease((int) array[i] - (int) 'a' + 65);
      } else if (array[i] == ' ') {
        robot.keyPress(KeyEvent.VK_SPACE);
        robot.delay(60);
        robot.keyRelease(KeyEvent.VK_SPACE);
      } else if (array[i] >= 'A' && array[i] <= 'Z') {
        robot.keyPress(KeyEvent.VK_SHIFT);
        robot.delay(60);
        robot.keyPress((int) array[i] - (int) 'A' + 65);
        robot.delay(10);
        robot.keyRelease((int) array[i] - (int) 'A' + 65);
        robot.delay(60);
        robot.keyRelease(KeyEvent.VK_SHIFT);
      } else if (array[i] >= '0' && array[i] <= '9') {
        robot.keyPress(KeyEvent.VK_SHIFT);
        robot.delay(60);
        robot.keyPress(KeyEvent.VK_0 + (int) (array[i] - '0'));
        robot.delay(60);
        robot.keyRelease(KeyEvent.VK_0 + (int) (array[i] - '0'));
        robot.delay(60);

        robot.keyRelease(KeyEvent.VK_SHIFT);
      }
      robot.delay(60);
    }
  }

  @SuppressWarnings("deprecation")
  public void mouseMoveAndClick(int x, int y) {
    robot.mouseMove(x, y);
    robot.delay(60);
    robot.mousePress(InputEvent.BUTTON1_MASK);
    robot.delay(60);
    robot.mouseRelease(InputEvent.BUTTON1_MASK);
    robot.delay(60);
  } // end mouseMoveAndClick

  @SuppressWarnings("deprecation")
  public void mouseMoveAndClickClick(int x, int y) {
    robot.mouseMove(x, y);
    robot.delay(30);
    robot.mousePress(InputEvent.BUTTON1_MASK);
    robot.delay(30);
    robot.mouseRelease(InputEvent.BUTTON1_MASK);
    robot.delay(30);
    robot.mousePress(InputEvent.BUTTON1_MASK);
    robot.delay(30);
    robot.mouseRelease(InputEvent.BUTTON1_MASK);
    robot.delay(30);
  } // end mouseMoveAndClickClick

  private void clickOn(Component c) {
    Point location = c.getLocationOnScreen();
    mouseMoveAndClick(location.x + (c.getWidth() / 2), location.y + (c.getHeight() / 2));
  }
}
