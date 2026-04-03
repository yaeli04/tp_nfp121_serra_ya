package question2;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class MarkModeleTexte {

  // TODO BeforeEach avec le ModeleTexte / ModeleTexte2. bof
  // TODO: mutualsiser entre les deux classes de test?
  @Test
  public void test_getText() {
    ModeleTexte modele = new ModeleTexte("zzz aaa, bbb www aaa yyy bbb ccc");
    assertNotNull(modele);
    assertEquals("[zzz, aaa, bbb, www, aaa, yyy, bbb, ccc]", modele.getTexte());
  }

  @Test
  public void test_getText2() {
    ModeleTexte modele = new ModeleTexte("..;;:");
    assertNotNull(modele);
    assertEquals("[]", modele.getTexte());
  }

  @Test
  public void test_getText3() {
    ModeleTexte modele = new ModeleTexte("! aaa!aaa");
    assertNotNull(modele);
    assertEquals("[!, aaa!aaa]", modele.getTexte());
  }

  @Test
  public void test_constructeur() {
    ModeleTexte modele = new ModeleTexte("zzz aaa, bbb www aaa yyy bbb ccc");
    assertNotNull(modele);
    assertEquals("zzz", modele.get(0));
    assertEquals(8, modele.size());
    assertEquals("ccc", modele.get(modele.size() - 1));
    assertEquals(1, modele.nbOccurrences("zzz"));
    assertEquals(2, modele.nbOccurrences("aaa"));
    assertEquals(2, modele.nbOccurrences("bbb"));
    assertEquals(1, modele.nbOccurrences("yyy"));
    assertEquals(1, modele.nbOccurrences("ccc"));
    assertEquals(0, modele.nbOccurrences("ddd"));
  }

  @Test
  public void test_retirer_nBOccurrences() {
    ModeleTexte modele = new ModeleTexte("zzz aaa, bbb www aaa yyy abb ccc");
    assertNotNull(modele);
    modele.retirerIfPrefixe("a");
    assertEquals("zzz", modele.get(0));
    assertEquals(5, modele.size());
    assertEquals("ccc", modele.get(modele.size() - 1));
    assertEquals(1, modele.nbOccurrences("zzz"));
    assertEquals(0, modele.nbOccurrences("aaa"));
    assertEquals(1, modele.nbOccurrences("bbb"));
    assertEquals(0, modele.nbOccurrences("abb"));
    assertEquals(1, modele.nbOccurrences("yyy"));
    assertEquals(1, modele.nbOccurrences("ccc"));
    assertEquals(0, modele.nbOccurrences("ddd"));
  }

  @Test
  public void test_retirer_rechercher() {
    ModeleTexte modele = new ModeleTexte("zzz aaa, bbb www aaa yyy abb ccc");
    assertNotNull(modele);
    modele.retirerIfPrefixe("a");
    assertEquals("zzz", modele.get(0));
    assertEquals(5, modele.size());
    assertEquals("ccc", modele.get(modele.size() - 1));
    assertTrue(modele.rechercher("zzz"));
    assertFalse(modele.rechercher("aaa"));
    assertTrue(modele.rechercher("bbb"));
    assertFalse(modele.rechercher("abb"));
    assertTrue(modele.rechercher("yyy"));
    assertTrue(modele.rechercher("ccc"));
    assertFalse(modele.rechercher("ddd"));
  }

  @Test
  public void test_croissant() {
    ModeleTexte modele = new ModeleTexte("zzz aaa, bbb www aaa yyy abb ccc");
    assertNotNull(modele);
    modele.ordonneCroissant();
    assertEquals("aaa", modele.get(0));
    assertEquals("aaa", modele.get(1));
    assertEquals("abb", modele.get(2));
    assertEquals(8, modele.size());
    assertEquals("zzz", modele.get(modele.size() - 1));
  }

  @Test
  public void test_methode_constructeur_chap() {
    ModeleTexte modele = new ModeleTexte(Chapitre2CoreJava2.CHAPITRE2);
    assertNotNull(modele);
    assertEquals("Core", modele.get(0), "premier élément est \"Core\" ???");
    assertEquals(2687, modele.size(), "taille est de 2687 ???");
    assertEquals("list", modele.get(modele.size() - 1), "dernier élément est \"list\" ???");
  }

  @Test
  public void test_Occurrence() {
    ModeleTexte modele = new ModeleTexte(Chapitre2CoreJava2.CHAPITRE2);
    assertNotNull(modele);
    // assertEquals(657, h.size(), " 657 mots sont attendus ???");
    java.lang.Integer i = modele.nbOccurrences("list");
    assertNotNull(i);
    assertEquals(68, i.intValue(), " \"list\" est présent 68 fois ????");
  }

  @Test
  public void test_recherher_absent() {
    ModeleTexte modele = new ModeleTexte(Chapitre2CoreJava2.CHAPITRE2);
    assertNotNull(modele);
    modele.retirerIfPrefixe("you2");
    java.lang.Integer i = modele.nbOccurrences("you2");
    assertNotNull(i);
    assertEquals(0, i.intValue(), " \"you\" a été retiré ????");
  }

  @Test
  public void test_apres_retirer() {
    ModeleTexte modele = new ModeleTexte(Chapitre2CoreJava2.CHAPITRE2);
    assertNotNull(modele);
    modele.retirerIfPrefixe("you");
    java.lang.Integer i = modele.nbOccurrences("you");
    assertNotNull(i);
    assertEquals(0, i.intValue(), " \"you\" a été retiré ????");
  }

  @Test
  public void test_apres_retirer2() {
    ModeleTexte modele = new ModeleTexte(Chapitre2CoreJava2.CHAPITRE2);
    assertNotNull(modele);
    modele.retirerIfPrefixe("lin");
    java.lang.Integer i = modele.nbOccurrences("linked");
    assertNotNull(i);
    assertEquals(0, i.intValue(), " \"linked\" n'a pas été retiré.");
    assertEquals(2644, modele.size());
  }

  @Test
  public void test_rechercher() {
    ModeleTexte modele = new ModeleTexte(Chapitre2CoreJava2.CHAPITRE2);
    assertNotNull(modele);
    assertEquals(true, modele.rechercher("you"));
  }

  @Test
  public void test_rechercher_apres_retirer() {
    ModeleTexte modele = new ModeleTexte(Chapitre2CoreJava2.CHAPITRE2);
    assertNotNull(modele);
    modele.retirerIfPrefixe("you");
    assertEquals(false, modele.rechercher("you"));
  }

  @Test
  public void test_trier_croissant() {
    ModeleTexte modele = new ModeleTexte("zzz aaa, bbb www aaa yyy abb ccc");
    assertNotNull(modele);
    modele.ordonneCroissant();
    assertEquals("[aaa, aaa, abb, bbb, ccc, www, yyy, zzz]", modele.getTexte());
  }

  @Test
  public void test_trier_decroissant() {
    ModeleTexte modele = new ModeleTexte("zzz aaa, bbb www aaa yyy abb ccc");
    assertNotNull(modele);
    modele.ordonneDecroissant();
    assertEquals("[zzz, yyy, www, ccc, bbb, abb, aaa, aaa]", modele.getTexte());
  }
}
