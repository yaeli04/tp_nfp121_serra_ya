package question3;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Set;
import org.junit.jupiter.api.Test;

public class Tests {

  // Envisagez de créer des méthodes auxiliaires pouvant
   // être appelées indifféremment sur HashSetFactory ou TreeSetFactory::
   //  public void aux(question3.Factory<???> f) {
   // Set<???> set = f.create();
   // for (int i = 20; i > 0; i--) set.add(i);
   // assertEquals(20, set.size());
  //}

    @Test
    public void test_TreeSetFactory() {
        TreeSetFactory<Integer> f = new TreeSetFactory<>();
        Set<Integer> ts = f.create();

        assertNotNull(ts, "appel de create retourne null ???");
        assertTrue(ts instanceof java.util.TreeSet);

        ts.add(2);
        ts.add(1);

        assertEquals("[1, 2]", ts.toString());
    }

    @Test
    public void test_HashSetFactory2() {
        HashSetFactory<Integer> f = new HashSetFactory<>();
        Set<Integer> hs = f.create();

        assertNotNull(hs, "create retourne null ???");
        assertTrue(hs instanceof java.util.HashSet);

        hs.add(2);
        hs.add(1);

        assertEquals(2, hs.size());
    }

    @Test
    public void test_HashSetFactoryNotNull() {
        HashSetFactory<Integer> f = new HashSetFactory<>();
        assertNotNull(f.create());
    }

    @Test
    public void test_TreeSetFactoryNotNull() {
        TreeSetFactory<Integer> f = new TreeSetFactory<>();
        assertNotNull(f.create());
    }
}

