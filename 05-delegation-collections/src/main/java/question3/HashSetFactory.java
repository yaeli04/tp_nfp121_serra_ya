package question3;

import java.util.HashSet;
import java.util.Set;

public class HashSetFactory<E> implements Factory<Set<E>> {

    @Override
    public Set<E> create() {
        return new HashSet<>();
    }
}