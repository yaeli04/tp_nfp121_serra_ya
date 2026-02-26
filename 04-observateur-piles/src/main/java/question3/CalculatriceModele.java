package question3;

import java.util.Observable;
import question3.tp3.PileI;
import question3.tp3.PilePleineException;
import question3.tp3.PileVideException;

// Ceci est le modèle de la calculatrice à pile. On délégue les
// opérations de la pile à une vraie pile, on met en place l'observable.
// Cette classe représente l'état et les opérations de la calculatrice.

@SuppressWarnings("deprecation")
public class CalculatriceModele extends Observable implements PileI<Integer>, ICalculatriceModele {
  // à compléter 

  public CalculatriceModele(PileI<Integer> pile) {
    super();
    // à compléter 
  }

  @Override
  public void empiler(Integer o) throws PilePleineException {
    // à compléter, cf question 3 
  }

  @Override
  public Integer depiler() throws PileVideException {
    return 0; // à compléter 
  }

  @Override
  public Integer sommet() throws PileVideException {
    return 0; // à compléter 
  }

  @Override
  public int capacite() {
    return 0; // à compléter 
  }

  @Override
  public int taille() {
    return 0; // à compléter 
  }

  @Override
  public boolean estVide() {
    return false; // à compléter 
  }

  @Override
  public boolean estPleine() {
    return false; // à compléter 
  }

  @Override
  public String toString() {
    return ""; // à compléter 
  }


  @Override
  public void add() throws PileVideException {
    // compléter 
  }

  @Override
  public void sub() throws PileVideException {
    // compléter 
  }

  @Override
  public void mul() throws PileVideException {
    // compléter 
  }

  @Override
  public void div() throws PileVideException {
    // compléter 
  }

  @Override
  public void clear() {
    // compléter 
  }

}
