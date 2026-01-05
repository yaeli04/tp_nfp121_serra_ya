package question2;

import java.util.Iterator;
import question1.PilePleineException;
import question1.PileVideException;

public class Pile4 
    implements PileI  {

  /**
   * la liste des Maillons/Elements. Plus exactement son premier élément, qui contient le suivant
   * etc.
   */
  private Maillon stk;

  /** la capacité de la pile */
  private int capacite;

  /** le nombre */
  private int nombre;

  /**
   * Classe interne "statique" contenant chaque élément de la chaine c'est une proposition, vous
   * pouvez l'ignorer !
   */
  private static class Maillon implements Cloneable {
    private Object element;
    private Maillon suivant;

    public Maillon(Object element, Maillon suivant) {
      this.element = element;
      this.suivant = suivant;
    }

    public Maillon suivant() {
      return this.suivant;
    }

    public Object element() {
      return this.element;
    }

  }

  @SuppressWarnings("rawtypes")
  class IterMaillons implements Iterator {
    private Maillon cursor;

    public IterMaillons(Maillon m) {
      this.cursor = m;
    }

    @Override
    public boolean hasNext() {
      return cursor != null;
    }

    @Override
    public Object next() {
      Object res = this.cursor.element();
      this.cursor = this.cursor.suivant();
      return res;
    }
  }

  /**
   * Création d'une pile.
   *
   * @param taille la taille de la pile, la taille doit être {@code > 0}
   */
  public Pile4(int taille) {
    if (taille <= 0) taille = CAPACITE_PAR_DEFAUT;
    this.stk = null;
    this.capacite = taille;
  }

  public Pile4() {
    this(PileI.CAPACITE_PAR_DEFAUT);
  }

  public void empiler(Object o) throws PilePleineException {
    if (estPleine()) throw new PilePleineException();
    // à compléter 
  }

  public Object depiler() throws PileVideException {
    if (estVide()) throw new PileVideException();
    // à compléter
    return null;
  }

  public Object sommet() throws PileVideException {
    if (estVide()) throw new PileVideException();
    // à compléter
    return null;
  }

  /**
   * Effectue un test de l'état de la pile.
   *
   * @return vrai si la pile est vide, faux autrement
   */
  public boolean estVide() {
    // à compléter
    return false; 
  }

  /**
   * Effectue un test de l'état de la pile.
   *
   * @return vrai si la pile est pleine, faux autrement
   */
  public boolean estPleine() {
    // à compléter
    return false; 
  }

  /**
   * Retourne une représentation en String d'une pile, contenant la représentation en String de
   * chaque élément.
   *
   * @return une représentation en String d'une pile
   */
  public String toString() {
    String s = "[";
    // à compléter 
    return s + "]";
  }


  public int capacite() {
    return this.capacite;
  }

  public int hashCode() {
    return toString().hashCode();
  }

  public int taille() {
    return nombre;
  }

  @SuppressWarnings("rawtypes")
  @Override
  public Iterator iterator() {
    return new IterMaillons(stk);
  }

  // equals 

}
