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

  // ⭐ Correction : ajout de PilePleineException
  void add() throws PileVideException, PilePleineException;

  void sub() throws PileVideException, PilePleineException;

  void mul() throws PileVideException, PilePleineException;

  void div() throws PileVideException, PilePleineException;

  void clear();

  // Méthodes d'Observable
  void addObserver(Observer o);

  void deleteObserver(Observer o);

  void deleteObservers();

  void notifyObservers();

  int countObservers();

  boolean hasChanged();
}
