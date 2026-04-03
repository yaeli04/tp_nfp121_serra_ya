package question2;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.*;
import java.awt.Robot;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MarkIHMListe {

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

  @BeforeEach
  public void setUp() throws java.lang.Exception {
    frame = new IHMListe();
    frame.pack();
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
    robot.delay(200);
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
    frame = null;
    robot.delay(200);
    System.gc();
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

    JButton button = f.getBoutonChercher();
    JLabel aff = f.getAfficheur();
    JTextField saisie = f.getSaisie();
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
    JTextField saisie = f.getSaisie();
    JButton button = f.getBoutonOccurrences();
    JLabel aff = f.getAfficheur();

    // occurrences("you");
    saisie.setText("you");
    button.doClick();
    Scanner sc = new Scanner(aff.getText());
    assertEquals("-->", sc.next(), "--> est attendu ???");
    try {
      int leNombre = sc.nextInt();
      assertEquals(36, leNombre, " Nombre d'occurrence de you est-il erroné ???");
    } catch (InputMismatchException ime) {
      fail("--> N, N : un entier est attendu ???");
    }
  }

  @Test
  public void test_IHMListe_tri_croissant() {
    Checkbox croissant = f.getBoutonCroissant();
    JTextArea res = f.getTextArea();

    // tri en ordre croissant
    clickOn(croissant);
    robot.delay(200);
    StringTokenizer st = new StringTokenizer(res.getText(), ", []");

    try {
      // On teste la croissance sur les 10 premières entrées.
      String spred = st.nextToken();
      for (int i = 0; i < 10; i = i + 1) {
        String s = st.nextToken();
        assertTrue(spred.compareTo(s) <= 0, "tri en ordre croissant ??? ");
        spred = s;
      }
    } catch (NoSuchElementException e) {
      fail("Exception pas de texte ??, IHMListe_tri ?? ");
    } catch (Exception e) {
      fail("exception inattendue ! " + e.getClass().getName());
    }
  }

  @Test
  public void test_IHMListe_tri_décroissant() {
    Checkbox decroissant = f.getBoutonDecroissant();
    JTextArea res = f.getTextArea();

    // tri en ordre decroissant
    clickOn(decroissant);
    robot.delay(200);
    StringTokenizer st = new StringTokenizer(res.getText(), ", []");
    try {
      // On teste la croissance sur les 10 premières entrées.
      String spred = st.nextToken();
      for (int i = 0; i < 10; i = i + 1) {
        String s = st.nextToken();
        assertTrue(spred.compareTo(s) >= 0, "tri en ordre croissant ??? ");
        spred = s;
      }
    } catch (NoSuchElementException e) {
      fail("Exception pas de texte ??, IHMListe_tri ?? ");
    } catch (Exception e) {
      fail("exception inattendue ! " + e.getClass().getName());
    }
  }

  @Test
  public void test_IHMListe_retirer() {
    JTextField saisie = f.getSaisie();
    JButton retirer = f.getBoutonRetirer();
    JButton chercher = f.getBoutonChercher();
    JLabel aff = f.getAfficheur();
    saisie.setText("you");

    clickOn(retirer);
    robot.delay(100);
    assertTrue(aff.getText().endsWith("true"), "\"you\" doit être présent, pour ce test");

    saisie.setText("you");
    chercher.doClick();
    assertTrue(aff.getText().endsWith("false"), "retrait est-il inopérant ??? ");

    retirer.doClick();
    assertTrue(aff.getText().endsWith("false"));
  }

  @Test
  public void test_IHMListe_retirer_et_occurrence() {
    JTextField saisie = f.getSaisie();
    JButton retirer = f.getBoutonRetirer();
    JButton rechercher = f.getBoutonChercher();
    JButton occurrence = f.getBoutonOccurrences();
    JLabel aff = f.getAfficheur();

    saisie.setText("lin");
    retirer.doClick();
    robot.delay(300);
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

  @Test
  public void test_IHMListe_retirer_et_occurrence_bis() {
    JTextField saisie = f.getSaisie();
    JButton retirer = f.getBoutonRetirer();
    JButton rechercher = f.getBoutonChercher();
    JButton occurrence = f.getBoutonOccurrences();
    JLabel aff = f.getAfficheur();
    saisie.setText("java");

    retirer.doClick();
    robot.delay(300);
    assertTrue(aff.getText().endsWith("true"), " le retrait d'un mot présent a échoué ???");

    saisie.setText("java");
    rechercher.doClick();
    robot.delay(300);
    assertTrue(aff.getText().endsWith("false"), "le retrait est-il inopérant ??? ");

    retirer.doClick();
    robot.delay(300);
    assertTrue(aff.getText().endsWith("false"));

    saisie.setText("java");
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

  @Test
  public void test_IHMListe_retirer_et_occurrence_ter() {
    JTextField saisie = f.getSaisie();
    JButton retirer = f.getBoutonRetirer();
    JButton rechercher = f.getBoutonChercher();
    JButton occurrence = f.getBoutonOccurrences();
    JLabel aff = f.getAfficheur();

    saisie.setText("scala");
    retirer.doClick();
    robot.delay(300);
    assertTrue(
        aff.getText().endsWith("false"), " le retrait d'un mot absent de la liste initiale ???");

    saisie.setText("scala");
    rechercher.doClick();
    robot.delay(300);
    assertTrue(aff.getText().endsWith("false"), "le retrait est-il inopérant ??? ");

    retirer.doClick();
    robot.delay(300);
    assertTrue(aff.getText().endsWith("false"));

    saisie.setText("scala");
    occurrence.doClick();
    robot.delay(300);
    Scanner sc = new Scanner(aff.getText());
    assertEquals("-->", sc.next(), "--> est attendu ???");
    try {
      int result = sc.nextInt();
      assertTrue(
          result == 0,
          " Nombre d'occurrence de scala est-il erroné ??? (??? après un retrait inopérant)");
    } catch (java.util.InputMismatchException e) {
      assertEquals(
          "???",
          sc.next(),
          "L'affichage du nombre d'occurrence doit être ??? d'un mot absent de la liste");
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
    robot.delay(60);
    robot.mousePress(InputEvent.BUTTON1_MASK);
    robot.delay(60);
    robot.mouseRelease(InputEvent.BUTTON1_MASK);
    robot.delay(60);
    robot.mousePress(InputEvent.BUTTON1_MASK);
    robot.delay(60);
    robot.mouseRelease(InputEvent.BUTTON1_MASK);
    robot.delay(160);
  } // end mouseMoveAndClickClick

  private void clickOn(Component c) {
    Point location = c.getLocationOnScreen();
    mouseMoveAndClick(location.x + (c.getWidth() / 2), location.y + (c.getHeight() / 2));
  }
}
