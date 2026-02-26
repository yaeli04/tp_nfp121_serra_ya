package question3;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Observable;
import java.util.Observer;
import java.util.Stack;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import question3.tp3.Pile2;

/**
 * NE TOUCHEZ PAS À CETTE CLASSE (elle sera écrasée par les tests de correction). Vous devez
 * implanter vos propres tests dans PileModeleTest
 *
 * <p>Les tests ci-dessous font appels à des méthodes auxiliaires de test cachées.
 */
@SuppressWarnings("deprecation")
public class MarkCalculatriceModele {
  private ICalculatriceModele pile;
  private Stack<Observable> stk = null;
  private int tailleAttendue = 0;

  private class ObserverTest implements Observer {
    public void update(Observable obs, Object arg) {
      // System.out.println("obs: " + obs);
      stk.push(obs);
      if (tailleAttendue != ((question3.CalculatriceModele) obs).taille()) {
        fail(
            " est-ce une notification avant le changement d'état du modèle ???"
                + (tailleAttendue == 0 ? " voir depiler" : ""));
      }
    }
  }

  @BeforeEach
  public void setUp() {
    pile = new question3.CalculatriceModele(new question3.tp3.Pile2<Integer>(5));
    pile.addObserver(new ObserverTest());
    stk = new Stack<Observable>();
  }

  public void test_PileModele_empiler() throws Exception {
    try {
      try {
        tailleAttendue = 1;
        pile.empiler(32);
        assertTrue(
            pile.toString().equals(stk.pop().toString()), "update sans effet, lors de empiler ???");
      } catch (java.util.EmptyStackException e) {
        fail("empiler ne notifie pas les observateurs inscrits ?, update est-il sans effet ?");
      }
    } catch (NoSuchMethodError e) {
      fail("exception, méthode inconnue ! " + e.getMessage());
    }
  }

  public void test_PileModele_depiler() throws Exception {
    try {
      try {
        try {
          tailleAttendue = 1;
          pile.empiler(32);
          assertTrue(
              pile.toString().equals(stk.pop().toString()),
              "update sans effet, lors de empiler ???");
        } catch (java.util.EmptyStackException e) {
          fail("empiler ne notifie pas les observateurs inscrits ?, update est-il sans effet ?");
        }
        // System.out.println("pile: " + pile);
        tailleAttendue = 0;
        Integer i = pile.depiler();
        assertTrue(i.equals(Integer.valueOf(32)), "l'élément empilé n'est pas restitué ???");
        assertTrue(
            pile.toString().equals(stk.pop().toString()), "update sans effet, lors de depiler ?");
      } catch (java.util.EmptyStackException e) {
        fail("depiler ne notifie pas les observateurs inscrits ???");
      }
    } catch (NoSuchMethodError e) {
      fail("exception, méthode inconnue ! " + e.getMessage());
    }
  }

  public void test_PileModele_depiler2() throws Exception {
    try {
      try {
        try {
          tailleAttendue = 1;
          pile.empiler(32);
          assertEquals(
              pile.toString(), stk.pop().toString(), "update sans effet, lors de empiler ???");
        } catch (java.util.EmptyStackException e) {
          fail("empiler ne notifie pas les observateurs inscrits ?, update-il est sans effet ?");
        }
        tailleAttendue = 0;
        pile.depiler();
        assertEquals(
            pile.toString(),
            stk.pop().toString(),
            "update trop tôt, est-il avant le dépiler effectif ?");
      } catch (java.util.EmptyStackException e) {
        fail("depiler ne notifie pas les observateurs inscrits ???");
      }
    } catch (NoSuchMethodError e) {
      fail("exception, méthode inconnue ! " + e.getMessage());
    }
  }

  public void test_PileModele_accesseurs() throws Exception {
    try {
      assertTrue(stk.empty());
      pile.estVide();
      assertTrue(stk.empty(), "update lors de estVide ??? ");
      try {
        tailleAttendue = 1;
        pile.empiler(32);
        assertEquals(
            pile.toString(), stk.pop().toString(), "update sans effet, lors de empiler ???");
      } catch (java.util.EmptyStackException e) {
        fail("empiler ne notifie pas les observateurs inscrits ???");
      }
      pile.sommet();
      assertTrue(stk.empty(), "update lors de sommet ??? ");

      pile.capacite();
      assertTrue(stk.empty(), "update lors de capacite ??? ");

      pile.estPleine();
      assertTrue(stk.empty(), "update lors de estPleine ??? ");

    } catch (NoSuchMethodError e) {
      fail("exception, méthode inconnue ! " + e.getMessage());
    }
  }

  @Test
  public void test_presence_fichiers_question3() {
    try {
      Class.forName("question3.CalculatriceModele");
      Class.forName("question3.Controleur");
      Class.forName("question3.VuePileCalculatrice");
      Class.forName("question3.VueIHMCalculette");
      Class.forName("question3.IHMCalculette");
    } catch (ClassNotFoundException e) {
      fail("classe absente " + e.getMessage());
    }
  }

  /* On teste que les opération ne touchent qu'aux 2 nombres les plus récemment ajoutés. */
  @Test
  public void test_CalcModele_add() throws Exception {
    CalculatriceModele m = new CalculatriceModele(new Pile2<Integer>());
    m.empiler(32);
    m.empiler(23);
    m.empiler(7);
    m.add();
    assertEquals(2, m.taille());
    assertEquals(30, m.sommet());
    m.depiler();
    assertEquals(32, m.sommet());
  }

  @Test
  public void test_CalcModele_sub() throws Exception {
    CalculatriceModele m = new CalculatriceModele(new Pile2<Integer>());
    m.empiler(32);
    m.empiler(23);
    m.empiler(7);
    m.sub();
    assertEquals(2, m.taille());
    assertEquals(16, m.sommet());
    m.depiler();
    assertEquals(32, m.sommet());
  }

  @Test
  public void test_CalcModele_mul() throws Exception {
    CalculatriceModele m = new CalculatriceModele(new Pile2<Integer>());
    m.empiler(32);
    m.empiler(23);
    m.empiler(7);
    m.mul();
    assertEquals(2, m.taille());
    assertEquals(161, m.sommet());
    m.depiler();
    assertEquals(32, m.sommet());
  }

  @Test
  public void test_CalcModele_div() throws Exception {
    CalculatriceModele m = new CalculatriceModele(new Pile2<Integer>());
    m.empiler(32);
    m.empiler(23);
    m.empiler(7);
    m.div();
    assertEquals(2, m.taille());
    assertEquals(3, m.sommet());
    m.depiler();
    assertEquals(32, m.sommet());
  }

  @Test
  public void test_CalcModele_add2() throws Exception {
    CalculatriceModele m = new CalculatriceModele(new Pile2<Integer>());
    m.empiler(32);
    m.empiler(23);
    m.empiler(7);
    m.add();
    assertEquals(2, m.taille());
    assertEquals(30, m.sommet());
    m.add();
    assertEquals(62, m.sommet());
  }

  @Test
  public void test_CalcModele_sub2() throws Exception {
    CalculatriceModele m = new CalculatriceModele(new Pile2<Integer>());
    m.empiler(32);
    m.empiler(23);
    m.empiler(7);
    m.sub();
    assertEquals(2, m.taille());
    assertEquals(16, m.sommet());
    m.add();
    assertEquals(48, m.sommet());
  }

  @Test
  public void test_CalcModele_mul2() throws Exception {
    CalculatriceModele m = new CalculatriceModele(new Pile2<Integer>());
    m.empiler(32);
    m.empiler(23);
    m.empiler(7);
    m.mul();
    assertEquals(2, m.taille());
    assertEquals(161, m.sommet());
    m.add();
    assertEquals(193, m.sommet());
  }

  @Test
  public void test_CalcModele_div2() throws Exception {
    CalculatriceModele m = new CalculatriceModele(new Pile2<Integer>());
    m.empiler(32);
    m.empiler(23);
    m.empiler(7);
    m.div();
    assertEquals(2, m.taille());
    assertEquals(3, m.sommet());
    m.add();
    assertEquals(35, m.sommet());
  }
}
