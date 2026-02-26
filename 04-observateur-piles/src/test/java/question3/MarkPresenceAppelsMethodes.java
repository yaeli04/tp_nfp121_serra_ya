package question3;

import java.io.IOException;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;
import util.InfoClass;
import util.InfoMethod;

@TestInstance(Lifecycle.PER_CLASS) // Une seule instance pour tous les tests.
class MarkPresenceAppelsMethodes {

  private static final String Q3VUE = "/question3/VueIHMCalculette.class";

  private static class T {
    private static final String TEST1 =
        "public void <init>(question3.ICalculatriceModele m, question3.Controleur c)\n"
            + "\t\tthrows Exceptions: java.awt.HeadlessException";
    private static final String ADDACTLIST =
        "javax.swing.JButton.addActionListener(Ljava/awt/event/ActionListener;)V";
    private static final String ADDACTLISTJTEXT =
        "javax.swing.JTextField.addActionListener(Ljava/awt/event/ActionListener;)V";
  }

  InfoMethod all; // pseudo -méthode avec tous les appels de la classe
  InfoClass info;
  InfoMethod test1, test2, test3;
  InfoMethod allTests; // avec tous les appels dans des méthodes de test
  InfoMethod constr;

  @BeforeAll
  public void setUp() throws IOException {
    // On lance la collecte d'infos (une seule fois avant les tests)
    info = new InfoClass(Q3VUE);
    // union de tous les appels de méthodes dans la classe
    all = info.get("#all#");
    System.out.println("INFO = " + info.toString());
    // pareil mais seulement les méthodes de test
    allTests = info.get("#alltests#");
    this.constr = info.get(T.TEST1);
  }

  @Test
  public void test_nombre_de_new_addActionListener() {
    constr.assertNbCallsGreater(
        T.ADDACTLIST,
        6,
        "Trop peu de addActionListener. Êtes vous sûr d'avoir mis des observateurs sur chaque bouton?");
  }

  @Test
  public void test_nombre_de_new_addActionListener2() {
    constr.assertNbCallsLesser(T.ADDACTLIST, 6, "Trop de addActionListener sur les boutons.");
  }

  @Test
  public void test_nombre_de_new_addActionListenerJTextField() {
    constr.assertNbCallsGreater(
        T.ADDACTLISTJTEXT,
        1,
        "Trop peu de addActionListener. Êtes vous sûr d'avoir mis un observateur sur la zone de texte?");
  }

  @Test
  public void test_nombre_de_new_addActionListenerJTextField2() {
    constr.assertNbCallsLesser(T.ADDACTLISTJTEXT, 1, "Trop de addActionListener sur JTextField");
  }
}
