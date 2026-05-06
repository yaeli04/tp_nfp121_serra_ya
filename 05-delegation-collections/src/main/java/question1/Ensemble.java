package question1;

import java.util.*;

public class Ensemble<T> extends AbstractSet<T> {

  protected java.util.Vector<T> table = new java.util.Vector<T>();

  public int size() {
    return table.size();
  }

  public Iterator<T> iterator() {
    return table.iterator();
  }
     @Override
    public boolean contains(Object o) {
        return table.contains(o);
    }

    @Override
    public boolean add(T t) {
        if (this.contains(t)) return false;
        return table.add(t);
    }
    @Override
    public boolean addAll(Collection<? extends T> c) {
        boolean modif = false;
        for (T x : c) {
            if (this.add(x)) modif = true;
        }
        return modif;
    }
    @Override
    public boolean removeAll(Collection<?> c) {
        boolean modif = false;
        for (Object x : c) {
            if (table.remove(x)) modif = true;
        }
        return modif;
    }
    @Override
    public boolean retainAll(Collection<?> c) {
        boolean modif = false;
        Vector<T> copie = new Vector<>(table);
        for (T x : copie) {
            if (!c.contains(x)) {
                table.remove(x);
                modif = true;
            }
        }
        return modif;
    }

  public Ensemble<T> union(Ensemble<? extends T> e) {
    //question1-2
    Ensemble<T> res = new Ensemble<>();
    res.addAll(this.table);   // 1er addAll
    res.addAll(e.table);      // 2e addAll
    return res;
}


  public Ensemble<T> inter(Ensemble<? extends T> e) {
    //question1-2
    Ensemble<T> res = new Ensemble<>();
    res.addAll(this.table);
    res.retainAll(e.table);
    return res;
}

  public Ensemble<T> diff(Ensemble<? extends T> e) {
    //question1-2
   Ensemble<T> res = new Ensemble<>();
    res.addAll(this.table);
    res.removeAll(e.table);
    return res;
}
public Ensemble<T> diffSym(Ensemble<? extends T> e) {
    Ensemble<T> u = this.union(e);
    Ensemble<T> i = this.inter(e);
    return u.diff(i);
}
 public Ensemble<T> diffsym(Ensemble<? extends T> e) {
        return diffSym(e);
    }

 @Override
public String toString() {
    StringBuilder sb = new StringBuilder("[");
    for (int i = 0; i < table.size(); i++) {
        sb.append(table.get(i));
        if (i < table.size() - 1) sb.append(" ");
    }
    sb.append("]");
    return sb.toString();
}
   
}