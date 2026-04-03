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

public class MarkIHMListe2 {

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

  /**
   * Met en place les engagements.
   *
   * <p>Méthode appelée avant chaque appel de méthode de test.
   */
  @BeforeEach
  public void setUp() throws java.lang.Exception {

    frame = new IHMListe2();
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    frame.pack();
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
    System.gc();
    robot.delay(200);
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
  public void test_IHMListe2_tri_annuler() {
    Checkbox croissant = f.getBoutonCroissant();
    JTextArea res = f.getTextArea();
    JButton annuler = f.getBoutonAnnuler();

    String avant = res.getText();

    // tri en ordre croissant
    clickOn(croissant);
    robot.delay(300);
    StringTokenizer st = new StringTokenizer(res.getText(), ", []");

    try {
      // test de l'ordre croissant
      String spred = st.nextToken();
      for (int i = 0; i < 10; i = i + 1) {
        String s = st.nextToken();
        assertTrue(spred.compareTo(s) <= 0, "tri en ordre croissant ??? ");
        spred = s;
      }
      annuler.doClick();
      robot.delay(300);
      if (!(avant.equals(res.getText()))) {
        fail("le texte initial n'est pas restitué ???");
      }

    } catch (NoSuchElementException e) {
      fail("Exception pas de texte ??, IHMListe2_tri ?? ");
    }
  }

  @Test
  public void test_IHMListe2_tri_annulerBis() {
    Checkbox decroissant = f.getBoutonDecroissant();
    JTextArea res = f.getTextArea();
    JButton annuler = f.getBoutonAnnuler();

    String avant = res.getText();
    // System.out.println(avant);
    robot.delay(300);
    // tri en ordre decroissant
    clickOn(decroissant);

    StringTokenizer st = new StringTokenizer(res.getText(), ", []");
    try {
      // test de l'ordre decroissant
      String spred = st.nextToken();
      for (int i = 0; i < 10; i = i + 1) {
        String s = st.nextToken();
        assertTrue(spred.compareTo(s) >= 0, "tri en ordre croissant ??? ");
        spred = s;
      }
    } catch (NoSuchElementException e) {
      fail("Exception pas de texte ??, IHMListe2_tri ?? ");
    }

    annuler.doClick();
    robot.delay(300);
    if (!(avant.equals(res.getText()))) {
      fail(" annuler ne restitue pas le texte initial ???");
    }
  }

  @Test
  public void test_IHMListe2_tri_annuler_2_fois() {
    Checkbox croissant = f.getBoutonCroissant();
    Checkbox decroissant = f.getBoutonDecroissant();
    JTextArea res = f.getTextArea();
    JButton annuler = f.getBoutonAnnuler();

    String avant = res.getText();
    // System.out.println(avant);

    // tri en ordre croissant
    clickOn(croissant);
    robot.delay(300);
    StringTokenizer st = new StringTokenizer(res.getText(), ", []");

    try {
      // test de l'ordre croissant
      String spred = st.nextToken();
      for (int i = 0; i < 10; i = i + 1) {
        String s = st.nextToken();
        assertTrue(spred.compareTo(s) <= 0, "tri en ordre croissant ??? ");
        spred = s;
      }
    } catch (NoSuchElementException e) {
      fail("Exception pas de texte ??, IHMListe2_tri ?? ");
    }

    // tri en ordre decroissant
    clickOn(decroissant);
    robot.delay(100);
    st = new StringTokenizer(res.getText(), ", []");
    try {
      // test de l'ordre croissant
      String spred = st.nextToken();
      for (int i = 0; i < 10; i = i + 1) {
        String s = st.nextToken();
        assertTrue(spred.compareTo(s) >= 0, "tri en ordre decroissant ??? ");
        spred = s;
      }
    } catch (NoSuchElementException e) {
      fail("Exception pas de texte ??, IHMListe2_tri ?? ");
    }

    annuler.doClick();
    robot.delay(300);
    annuler.doClick();
    robot.delay(300);
    if (!(avant.equals(res.getText()))) {
      fail(" annuler 2 fois, ne semble pas fonctionner ???");
    }
  }

  //
  @Test
  public void test_IHMListe2_retirer_annuler() {
    JTextField saisie = f.getSaisie();
    JLabel aff = f.getAfficheur();
    JTextArea res = f.getTextArea();
    JButton annuler = f.getBoutonAnnuler();
    JButton retirer = f.getBoutonRetirer();
    JButton rechercher = f.getBoutonChercher();

    String avant = res.getText();
    saisie.setText("you");
    retirer.doClick();
    robot.delay(300);
    assertTrue(aff.getText().endsWith("true"), "\"you\" doit être présent");

    saisie.setText("you");
    retirer.doClick();
    robot.delay(300);
    assertTrue(aff.getText().endsWith("false"), "retrait est-il inopérant ??? ");

    rechercher.doClick();
    robot.delay(300);
    assertTrue(aff.getText().endsWith("false"));

    annuler.doClick();
    robot.delay(300);
    if (!(avant.equals(res.getText()))) {
      fail(" après 2 retraits (un succès et un échec), annuler ne fonctionne pas ???");
    }
  }

  @Test
  public void test_IHMListe2_retirer_annuler_simple() {
    JTextField saisie = f.getSaisie();
    JLabel aff = f.getAfficheur();
    JTextArea res = f.getTextArea();
    JButton annuler = f.getBoutonAnnuler();
    JButton retirer = f.getBoutonRetirer();

    String avant = res.getText();
    saisie.setText("you");
    retirer.doClick();
    assertTrue(aff.getText().endsWith("true"), "\"you\" doit être présent");

    annuler.doClick();
    assertTrue(
        avant.equals(res.getText()), " après un retrait en succès, annuler ne fonctionne pas ???");
  }

  //
  @Test
  public void test_IHMListe2_retirer_annulerBis() {
    JTextField saisie = f.getSaisie();
    JLabel aff = f.getAfficheur();
    JTextArea res = f.getTextArea();
    JButton annuler = f.getBoutonAnnuler();
    JButton retirer = f.getBoutonRetirer();

    saisie.setText("Java");
    retirer.doClick();
    robot.delay(300);
    assertTrue(aff.getText().endsWith("true"), "\"Java\" doit être présent");

    saisie.setText("Java");
    retirer.doClick();
    robot.delay(300);
    assertTrue(aff.getText().endsWith("false"), "retrait est-il inopérant ??? ");

    String av = res.getText();
    annuler.doClick();
    robot.delay(300);
    assertFalse(
        av.equals(res.getText()),
        " retirer un élément absent engendre-t-il une sauvegarde, curieux ???");
  }

  @Test
  public void test_IHMListe2_occurrence_annuler() {
    JTextField saisie = f.getSaisie();
    JLabel aff = f.getAfficheur();
    JButton annuler = f.getBoutonAnnuler();
    JButton retirer = f.getBoutonRetirer();
    JButton occurrence = f.getBoutonOccurrences();

    // Rechercher("you");
    saisie.setText("you");
    occurrence.doClick();
    robot.delay(300);
    Scanner sc = new Scanner(aff.getText());
    assertEquals("-->", sc.next(), "--> est attendu ???");
    try {
      int leNombre = sc.nextInt();
      assertEquals(36, leNombre, " Nombre d'occurrence est-il erroné ???");
    } catch (InputMismatchException ime) {
      fail("--> N, N : un entier est attendu ???");
    }

    retirer.doClick();
    robot.delay(300);
    assertTrue(aff.getText().endsWith("true"), "\"you\" doit être présent");

    occurrence.doClick();
    robot.delay(300);
    sc.close();
    sc = new Scanner(aff.getText());
    assertEquals("-->", sc.next(), "--> est attendu ???");
    assertEquals(0, sc.nextInt(), " Nombre d'occurrence doit être nul après un retrait ???");

    annuler.doClick();
    robot.delay(300);
    occurrence.doClick();
    robot.delay(300);
    sc.close();
    sc = new Scanner(aff.getText());
    assertEquals("-->", sc.next(), "--> est attendu ???");

    try {
      int result = sc.nextInt();
      assertTrue(
          result == 36,
          " le nombre d'occurrence est-il erroné ?, après l'annulation d'un retrait ???");
    } catch (java.util.InputMismatchException e) {
      fail("L'affichage du nombre d'occurrence doit être un nombre");
    }
  }

  @Test
  public void test_IHMListe2_occurrence_annuler_bis() {
    JTextField saisie = f.getSaisie();
    JLabel aff = f.getAfficheur();
    JButton annuler = f.getBoutonAnnuler();
    JButton retirer = f.getBoutonRetirer();
    JButton occurrence = f.getBoutonOccurrences();

    // Rechercher("there");
    saisie.setText("there");
    occurrence.doClick();
    robot.delay(300);
    Scanner sc = new Scanner(aff.getText());
    assertEquals("-->", sc.next(), "--> est attendu ???");
    try {
      int leNombre = sc.nextInt();
      assertEquals(7, leNombre, " Nombre d'occurrence est-il erroné ???");
    } catch (InputMismatchException ime) {
      fail("--> N, N : un entier est attendu ???");
    }

    retirer.doClick();
    robot.delay(300);
    assertTrue(aff.getText().endsWith("true"), "\"there\" doit être présent");

    occurrence.doClick();
    robot.delay(300);
    sc.close();
    sc = new Scanner(aff.getText());
    assertEquals("-->", sc.next(), "--> est attendu ???");
    assertEquals(0, sc.nextInt(), " Nombre d'occurrence doit être = 0 après un retrait ???");

    saisie.setText("the");
    occurrence.doClick();
    robot.delay(300);
    sc.close();
    sc = new Scanner(aff.getText());
    assertEquals("-->", sc.next(), "--> est attendu ???");
    try {
      int leNombre = sc.nextInt();
      assertEquals(214, leNombre, " Nombre d'occurrence est-il erroné ???");
    } catch (InputMismatchException ime) {
      fail("--> N, N : un entier est attendu ???");
    }

    annuler.doClick();
    robot.delay(300);
    sc.close();
    sc = new Scanner(aff.getText());
    assertEquals("-->", sc.next(), "--> est attendu ???");
    try {
      int leNombre = sc.nextInt();
      assertEquals(214, leNombre, " Nombre d'occurrence est-il erroné ???");
    } catch (InputMismatchException ime) {
      fail("--> N, N : un entier est attendu ???");
    }

    saisie.setText("there");
    occurrence.doClick();
    robot.delay(300);
    sc.close();
    sc = new Scanner(aff.getText());
    assertEquals("-->", sc.next(), "--> est attendu ???");
    try {
      int leNombre = sc.nextInt();
      assertEquals(7, leNombre, " Nombre d'occurrence est-il erroné ???");
    } catch (InputMismatchException ime) {
      fail("--> N, N : un entier est attendu ???");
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
        robot.delay(60);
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
    robot.delay(300);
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
