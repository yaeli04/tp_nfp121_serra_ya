package question1;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import question1.VisiteurInfixe;
import question1.VisiteurPostfixe;

public class TestsACompleter {
  //Ajoutez des variables pour les tests suivants  
  private Variable v1;
  private Variable v2;
  private Variable v3;
  private Variable v4;

  private Memoire m;
  private Variable i, j;
  private VisiteurExpression<Integer> ve;
  private VisiteurExpression<String> vp, vi;

  @BeforeEach
  public void setUp() {
     m = new Memoire();
      i = new Variable(m, "i");
      j = new Variable(m, "j");

      ve = new VisiteurEvaluation(m);
      vi = new VisiteurInfixe(m);
      vp = new VisiteurPostfixe(m);
      v1 = new Variable(new Memoire(), "v1");
      v2 = new Variable(new Memoire(), "v2");
      v3 = new Variable(new Memoire(), "v3");
      v4 = new Variable(new Memoire(), "v4");
  }

  @Test
  public void testUneAddition() {
    Expression expr = new Addition(new Constante(3), new Constante(2));
    assertEquals(5, expr.accepter(ve).intValue(), " 3+2 != 5 ?, curieux ");
  }

  @Test
  public void testUneMultiplication() {
    Expression expr = new Multiplication(new Constante(3), new Constante(2));
    assertEquals(6, expr.accepter(ve).intValue(), " 3*2 != 6 ?, curieux ");
  }

  @Test
  public void testUneDivision() {
    Expression expr = new Division(new Constante(3), new Constante(2));
    assertEquals(1, expr.accepter(ve).intValue(), " 3/2 != 1 ?, curieux ");
  }

  @Test
  public void testUneSoustraction3() {
    Expression expr = new Soustraction(new Constante(3), new Constante(2));
    assertEquals(1, expr.accepter(ve).intValue(), " 3-2 != 1 ?, curieux ");
  }

  @Test
  public void testVisiteurInfixe() {
    Expression expr = new Addition(new Constante(3), new Constante(2));
    assertEquals(expr.accepter(vi), "(3 + 2)");
  }

  //compléter
  @Test
  public void testVariable() {
    m.ecrire("i", 7);
    assertEquals(7, i.accepter(ve));
}

@Test
public void testExpressionImbriquee() {
    Expression expr = new Multiplication(
            new Addition(new Constante(3), new Constante(2)),
            new Soustraction(new Constante(10), new Constante(4))
    );
    assertEquals(5 * 6, expr.accepter(ve));
}

@Test
public void testVisiteurInfixeComplexe() {
    Expression expr = new Multiplication(
            new Addition(new Constante(3), new Constante(2)),
            new Constante(4)
    );
    assertEquals("((3 + 2) * 4)", expr.accepter(vi));
}

@Test
public void testVisiteurPostfixe() {
    Expression expr = new Addition(new Constante(3), new Constante(2));
    assertEquals("(3,2)+", expr.accepter(vp));
}

@Test
public void testAffectationMemoire() {
    m.ecrire("i", 0);
    Expression expr = new Addition(i, new Constante(5));
    assertEquals(5, expr.accepter(ve));
}

@Test
public void testDivisionEntiere() {
    Expression expr = new Division(new Constante(7), new Constante(3));
    assertEquals(2, expr.accepter(ve));
}
@Test
public void testDivisionAvecVariable() {
    m.ecrire("i", 10);
    Expression expr = new Division(i, new Constante(2));
    assertEquals(5, expr.accepter(ve));
}

@Test
public void testDivisionImbriquee() {
    Expression expr = new Division(
        new Multiplication(new Constante(8), new Constante(3)),
        new Constante(6)
    );
    assertEquals(4, expr.accepter(ve));
}

@Test
public void testVariableDansExpression() {
    Variable x = new Variable(m, "x");
    m.ecrire("x", 9);
    Expression expr = new Addition(x, new Constante(1));
    assertEquals(10, expr.accepter(ve));
}

@Test
public void testDeuxVariables() {
    Variable x = new Variable(m, "x");
    Variable y = new Variable(m, "y");
    m.ecrire("x", 3);
    m.ecrire("y", 4);
    Expression expr = new Multiplication(x, y);
    assertEquals(12, expr.accepter(ve));
}

@Test
public void testVariable1() {
    Variable x = new Variable(m, "x");
    m.ecrire("x", 5);
    assertEquals(5, x.accepter(ve));
}

@Test
public void testVariable2() {
    Variable y = new Variable(m, "y");
    m.ecrire("y", 3);
    Expression expr = new Addition(y, new Constante(2));
    assertEquals(5, expr.accepter(ve));
}

@Test
public void testVariable3() {
    Variable a = new Variable(m, "a");
    m.ecrire("a", 10);
    Expression expr = new Multiplication(a, new Constante(2));
    assertEquals(20, expr.accepter(ve));
}

@Test
public void testVariable4() {
    Variable b = new Variable(m, "b");
    m.ecrire("b", 8);
    Expression expr = new Soustraction(b, new Constante(3));
    assertEquals(5, expr.accepter(ve));
}

}
