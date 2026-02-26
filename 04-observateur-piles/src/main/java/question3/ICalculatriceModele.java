package question3;

import java.util.Observer;
import question3.tp3.PilePleineException;
import question3.tp3.PileVideException;

@SuppressWarnings("deprecation")
public interface ICalculatriceModele {

  void empiler(Integer o) throws PilePleineException;

  Integer depiler() throws PileVideException;

  Integer sommet() throws PileVideException;

  int capacite();

  int taille();

  boolean estVide();

  boolean estPleine();

  String toString();

  void add() throws PileVideException;

  void sub() throws PileVideException;

  void mul() throws PileVideException;

  void div() throws PileVideException;

  void clear();

  /* Les méthodes venant de Observable. On aurait préféré mettre
   * un extends ci-dessus mais il n'existe pas d'interface pour
   * Observable dans la bibliothèque java. */

  void addObserver(Observer o);

  void deleteObserver(Observer o);

  void deleteObservers();

  void notifyObservers();

  int countObservers();

  boolean hasChanged();
}
