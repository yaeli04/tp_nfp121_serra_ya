package question1;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class EnsembleTest {
  // Classe de tests à étendre. Les tests de notation consultent
  // cette classe et vérifient que vous testez suffisamment de cas.
   @Test
    public void testAdd() {
        Ensemble<String> e = new Ensemble<>();
        assertTrue(e.add("a"));     // ajout normal
        assertFalse(e.add("a"));    // doublon
        assertEquals(1, e.size());
    }

  @Test
  public void test_Ensemble_Union() { // {2,3} union {3,4}={2,3,4}
    question1.Ensemble<Integer> e1 = new Ensemble<>();
    e1.add(2);
    e1.add(3);
    question1.Ensemble<Integer> e2 = new Ensemble<>();
    e2.add(4);
    e2.add(3);
    question1.Ensemble<Integer> union = e1.union(e2);
    // À compléter.
    assertEquals(3, union.size());
    assertTrue(union.contains(2));
    assertTrue(union.contains(3));
    assertTrue(union.contains(4)); 
  }
  // complete
   @Test
    public void test_Ensemble_Inter() { // {2,3} inter {3,4} = {3}
        Ensemble<Integer> e1 = new Ensemble<>();
        e1.add(2);
        e1.add(3);

        Ensemble<Integer> e2 = new Ensemble<>();
        e2.add(4);
        e2.add(3);

        Ensemble<Integer> inter = e1.inter(e2);

        assertEquals(1, inter.size());
        assertTrue(inter.contains(3));
        assertFalse(inter.contains(2));
        assertFalse(inter.contains(4));
    }
   @Test
    public void test_Ensemble_Diff() { // {2,3} diff {3,4} = {2}
        Ensemble<Integer> e1 = new Ensemble<>();
        e1.add(2);
        e1.add(3);

        Ensemble<Integer> e2 = new Ensemble<>();
        e2.add(4);
        e2.add(3);

        Ensemble<Integer> diff = e1.diff(e2);

        assertEquals(1, diff.size());
        assertTrue(diff.contains(2));
        assertFalse(diff.contains(3));
    }
    @Test
     public void test_Ensemble_DiffSym() { // {2,3} Δ {3,4} = {2,4}
        Ensemble<Integer> e1 = new Ensemble<>();
        e1.add(2);
        e1.add(3);

        Ensemble<Integer> e2 = new Ensemble<>();
        e2.add(4);
        e2.add(3);

        Ensemble<Integer> diffSym = e1.diffSym(e2);

        assertEquals(2, diffSym.size());
        assertTrue(diffSym.contains(2));
        assertTrue(diffSym.contains(4));
        assertFalse(diffSym.contains(3));
    }
}
