package question3;

import static org.junit.jupiter.api.Assertions.*;

import java.util.regex.Pattern;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import question1.*;
import question2.*;

public class MarkVisiteurToString {

  private Variable x, y;
  private VisiteurInstruction<String> vs;

  @BeforeEach
  public void setUp() {
    Contexte m = new Memoire();
    x = new Variable(m, "x", 3);
    y = new Variable(m, "y", 5);
    new Variable(m, "z", 2);

    VisiteurExpression<String> ves = new VisiteurInfixe(m);
    VisiteurExpressionBooleenne<String> vbs = new VisiteurBoolToString(ves);
    vs = new VisiteurInstToString(ves, vbs);
  }

  @Test
  public void testAffectation() {
    // x := 12
    Instruction i = new Affectation(x, new Constante(12));
    String str = vs.contexte().toString() + i.accepter(vs);
    assertTrue(str.endsWith("x := 12"));
    // x := x + x1;
    i = new Affectation(x, new Addition(x, y));
    str = vs.contexte().toString() + i.accepter(vs);
    assertTrue(str.endsWith("x := (x + y)"));
  }

  @Test
  public void testSequence() {
    Instruction i =
        new Sequence(
            new Affectation(x, new Constante(1)),
            new Affectation(x, new Addition(x, new Constante(1))));
    String str = vs.contexte().toString() + i.accepter(vs);
    String s = "x := 1 ; x := ( x + 1 )";
    assertMatch(s, str);
  }

  @Test
  public void testSelection() {
    // if(x<10) x = 1; else x = 2;
    assertTrue(vs.contexte().lire("x") < 10);
    Instruction i =
        new Selection( //
            new Inf(x, new Constante(10)), //
            new Affectation(x, new Constante(1)), //
            new Affectation(x, new Constante(2)));
    String str = vs.contexte().toString() + i.accepter(vs);
    String expected;
    // assertTrue(str.endsWith("si(x < 10) alors x := 1 sinon x := 2 fsi"));

    Instruction i1 =
        new Selection( //
            new Sup(x, new Constante(10)), //
            new Affectation(x, new Constante(1)), //
            new Affectation(x, new Constante(2)));
    str = vs.contexte().toString() + i1.accepter(vs);
    expected = "si ( x > 10 ) alors x := 1 sinon x := 2 fsi";
    assertMatch(expected, str);

    Instruction i2 =
        new Selection(new Sup(x, new Constante(10)), new Affectation(x, new Constante(1)));
    str = vs.contexte().toString() + i2.accepter(vs);
    expected = "si ( x > 10 ) alors x := 1 fsi";
    assertMatch(expected, str);
    //    assertTrue(Pattern.matches(relaxSpacesIn("si (x > 10) alors x := 1 fsi"), str), "Le code
    // \""+str+"\"ne semble pas correspondre.");

    Instruction i3 =
        new Selection(new Inf(x, new Constante(10)), new Affectation(x, new Constante(1)));
    str = vs.contexte().toString() + i3.accepter(vs);
    expected = "si ( x < 10 ) alors x := 1 fsi";
    assertMatch(expected, str);
  }

  @Test
  public void testTantQue() {
    Instruction i =
        new Sequence( //
            new Affectation(x, new Constante(1)), //
            new TantQue(
                new Inf(x, new Constante(10)), //
                new Affectation(x, new Addition(x, new Constante(1)))));
    String str = vs.contexte().toString() + i.accepter(vs);
    String s = "x := 1 ; tantque ( x < 10 ) faire x := ( x + 1 ) ftq";
    assertMatch(s, str);
  }

  @Test
  public void testPour() {
    Instruction i = new Affectation(y, new Constante(1));
    i.accepter(vs);

    Instruction i1 =
        new Pour( //
            new Affectation(x, new Constante(0)), //
            new Inf(x, new Constante(10)), //
            new Affectation(x, new Addition(x, new Constante(1))), //
            new Affectation(y, new Addition(y, new Constante(1))));
    String str = vs.contexte().toString() + i1.accepter(vs);
    String s = "pour ( x := 0 , ( x < 10 ) , y := ( y + 1 ) ) x := (x + 1) fpour";
    assertMatch(s, str);
  }

  //  String s = ;
  //  assertMatch(s, str);

  @Test
  public void testAfficher() {
    Instruction i = new Afficher(new Constante(10));
    String str = vs.contexte().toString() + i.accepter(vs);
    String s = "afficher ( 10 )";
    assertMatch(s, str);
  }

  @Test
  public void testAssertion() {
    vs.contexte().ecrire("x", 10);
    Instruction i = new Assertion(new Egal(x, new Constante(10)));
    String str = vs.contexte().toString() + i.accepter(vs);
    String s = "assertion( ( x = 10 ) )";
    assertMatch(s, str);
  }

  /* ********************* Utilitaires ************************** */

  private boolean endsWithLetter(String s) {
    if (s == null || s.length() == 0) {
      return false;
    } else {
      return Character.isLetter(s.charAt(s.length() - 1));
    }
  }

  private boolean startsWithLetter(String s) {
    if (s == null || s.length() == 0) {
      return false;
    } else {
      return Character.isLetter(s.charAt(0));
    }
  }

  /**
   * Retourne la regexp permettant de reconnaître la chaine s même si certains espaces sont répétés.
   * Précaution un peu inutile étant donné le langage traité: on n'autrise pas zéro espace entr deux
   * lettres (ex: si s contient "x y" on n'autorise pas "xy", en revanche si s contient "x (" on
   * autorise "x(")
   *
   * @param s la chaîne à reconnaître
   * @return la regexp reconnaître la chaine s modulo certains espaces
   */
  private String relaxSpacesIn(String s) {
    String splitted[] = s.split("\\s");
    StringBuilder sb = new StringBuilder();
    boolean lastEndsWithALetter = false;
    for (String w : splitted) {
      boolean startsWithALetter = startsWithLetter(w);
      if (lastEndsWithALetter && startsWithALetter) {
        sb.append("\\s+").append(Pattern.quote(w));
      } else {
        sb.append("\\s*").append(Pattern.quote(w));
      }
      lastEndsWithALetter = endsWithLetter(w);
    }
    String res = sb.toString();
    return res;
  }

  /**
   * fonction de test junit vérifiant que la chaîne attendue est contenue dans la chaîne obtenue,
   * éventuellement avec des espacements différents.
   *
   * @param expected la chaîne attendue
   * @param actual la chaîne obtenue
   */
  private void assertMatch(String expected, String actual) {
    String expRelaxed = ".*" + relaxSpacesIn(expected) + ".*";
    assertTrue(
        Pattern.matches(expRelaxed, actual),
        "\n La chaîne:\n   [\""
            + actual
            + "\"]\n devrait contenir la chaîne:\n   [\""
            + expected
            + "\"].\n"
            + " - en particulier les parenthèses doivent être exactement celles-là\n"
            + " - les espaces en revanche n'ont pas à être parfaitement identiques.\n");
  }
}
