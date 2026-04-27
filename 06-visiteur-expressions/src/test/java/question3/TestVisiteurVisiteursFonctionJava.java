package question3;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import question1.*;

/*
 * Ces tests sont spécifiquement pour le noeud FonctionJava. Comme le traitement de ce
 * noeud est optionnel, ce fichier de test n'est pas dans le squelette du tp, seulement
 * dans la correction.
 */

public class TestVisiteurVisiteursFonctionJava {

  private VisiteurExpression<Integer> ve;
  private VisiteurExpression<String> veinfx;
  private VisiteurExpression<String> vepostfx;
  private FonctionJava fct, fct2, fct3;
  private Expression e;

  @SuppressWarnings("unused")
  private Variable x, y, i, i2, z;
  private Contexte m; // ici uniquement pour le 1er test

  @BeforeEach
  public void setUp() {
    m = new Memoire();
    x = new Variable(m, "x", 3);
    y = new Variable(m, "y", 5);
    i = new Variable(m, "i", 3);
    i2 = new Variable(m, "i2", -7);
    z = new Variable(m, "z", 2);
    fct = new FonctionJava("java.lang.Math.abs", i);
    fct2 = new FonctionJava("java.lang.Math.abs", i2);
    fct3 = new FonctionJava("java.lang.Math.min", i, i2);
    e =
        new Addition(
            new FonctionJava("java.lang.Math.min", new Constante(-27), new Constante(-28)),
            new FonctionJava("java.lang.Math.abs", new Constante(-27)));
    ve = new VisiteurEvaluation(m);
    veinfx = new VisiteurInfixe(m);
    vepostfx = new VisiteurPostfixe(m);
  }

  @Test
  public void testFonctionAbs1() {
    assertEquals(3, fct.accepter(ve).intValue(), " Un appel de fonction?");
  }

  @Test
  public void testFonctionAbs2() {
    assertEquals(7, fct2.accepter(ve).intValue(), " Un appel de fonction?");
  }

  @Test
  public void testFonctionMin() {
    assertEquals(-7, fct3.accepter(ve).intValue(), " Un appel de fonction?");
  }

  @Test
  public void testMinPlusAbs() {
    assertEquals(-1, e.accepter(ve).intValue(), " Un appel de fonction?");
  }

  @Test
  public void testFonctionAbsinfx1() {
    assertEquals("java.lang.Math.abs(i)", fct.accepter(veinfx));
  }

  @Test
  public void testFonctionAbsinfx2() {
    assertEquals("java.lang.Math.abs(i2)", fct2.accepter(veinfx));
  }

  @Test
  public void testFonctionMininf() {
    assertEquals("java.lang.Math.min(i,i2)", fct3.accepter(veinfx));
  }

  @Test
  public void testMinPlusAbsinf() {
    assertEquals(
        "(java.lang.Math.min(-27,-28) + java.lang.Math.abs(-27))",
        e.accepter(veinfx),
        " Un appel de fonction?");
  }

  @Test
  public void testFonctionAbspostfx1() {
    assertEquals("(i)java.lang.Math.abs", fct.accepter(vepostfx));
  }

  @Test
  public void testFonctionAbspostfx2() {
    assertEquals("(i2)java.lang.Math.abs", fct2.accepter(vepostfx));
  }

  @Test
  public void testFonctionMinpostfx() {
    assertEquals("(i,i2)java.lang.Math.min", fct3.accepter(vepostfx));
  }

  @Test
  public void testMinPlusAbspostfx() {
    assertEquals(
        "((-27,-28)java.lang.Math.min,(-27)java.lang.Math.abs)+",
        e.accepter(vepostfx),
        " Un appel de fonction?");
  }
}
