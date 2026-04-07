package question1;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
public class TestPatternObservateur {

  @Test
  public void testNotify() {
    ConcreteSubject list;
    ConcreteObserver observer;

    list = new ConcreteSubject(); 
    observer = new ConcreteObserver(); 
    list.addObserver(observer); 
    list.insert("il fait beau, ce matin"); 

    assertFalse(observer.senders().empty()); 
    assertEquals(list, observer.senders().pop()); 
    assertEquals("il fait beau, ce matin", observer.arguments().pop()); 
  }

  // une liste, 2 observateurs
  @Test
  public void test1() {
    ConcreteSubject l1 = new ConcreteSubject();
    ConcreteObserver o1 = new ConcreteObserver();
    ConcreteObserver o2 = new ConcreteObserver();

    l1.addObserver(o1);
    l1.addObserver(o2);

    l1.insert("test");
    l1.insert(" 1 ");

    // Vérification pour o1
    assertEquals(l1, o1.senders().pop());
    assertEquals(" 1 ", o1.arguments().pop());
    assertEquals(l1, o1.senders().pop());
    assertEquals("test", o1.arguments().pop());

    // Vérification pour o2
    assertEquals(l1, o2.senders().pop());
    assertEquals(" 1 ", o2.arguments().pop());
    assertEquals(l1, o2.senders().pop());
    assertEquals("test", o2.arguments().pop());

    // ne pas modifier ces lignes
    assertTrue(o1.senders().empty() && o1.arguments().empty());
    assertTrue(o2.senders().empty() && o2.arguments().empty());
  }

  // deux listes, 1 observateur
  @Test
  public void test2() {
    ConcreteSubject l1 = new ConcreteSubject();
    ConcreteSubject l2 = new ConcreteSubject();

    ConcreteObserver o = new ConcreteObserver();

    l1.addObserver(o);
    l2.addObserver(o);

    l1.insert("testA");
    l1.insert(" A ");
    l2.insert("testB");
    l2.insert(" B ");

    // Vérification des notifications venant de l2
    assertEquals(l2, o.senders().pop());
    assertEquals(" B ", o.arguments().pop());
    assertEquals(l2, o.senders().pop());
    assertEquals("testB", o.arguments().pop());

    // Vérification des notifications venant de l1
    assertEquals(l1, o.senders().pop());
    assertEquals(" A ", o.arguments().pop());
    assertEquals(l1, o.senders().pop());
    assertEquals("testA", o.arguments().pop());

    // ne pas modifier cette ligne
    assertTrue(o.senders().empty() && o.arguments().empty());
  }

  // deux listes, 2 observateurs
 @Test
public void test3() {
    ConcreteSubject l1 = new ConcreteSubject();
    ConcreteSubject l2 = new ConcreteSubject();

    ConcreteObserver o1 = new ConcreteObserver();
    ConcreteObserver o2 = new ConcreteObserver();

    l1.addObserver(o1);
    l1.addObserver(o2);
    l2.addObserver(o1);
    l2.addObserver(o2);

    // Vérifier countObservers()
    assertEquals(2, l1.countObservers());
    assertEquals(2, l2.countObservers());

    // deleteObserver : enlever o1 de l1
    l1.deleteObserver(o1);
    assertEquals(1, l1.countObservers());

    // enlever aussi o2 de l1 pour arriver à 0
    l1.deleteObserver(o2);
    assertEquals(0, l1.countObservers());

    // deleteObservers : enlever tous les observateurs de l2
    l2.deleteObservers();
    assertEquals(0, l2.countObservers());

    // vider les piles
    o1.senders().clear();
    o1.arguments().clear();
    o2.senders().clear();
    o2.arguments().clear();

    // ne pas modifier ces lignes
    assertTrue(o1.senders().empty());
    assertTrue(o2.senders().empty());
    assertTrue(l1.countObservers() == 0);
    assertTrue(l2.countObservers() == 0);
}
}