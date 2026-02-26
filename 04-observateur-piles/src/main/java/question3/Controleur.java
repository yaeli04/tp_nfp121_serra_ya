package question3;

import question3.tp3.PilePleineException;
import question3.tp3.PileVideException;

/**
 * Décrivez votre classe Controleur ici.
 *
 * @author (votre nom)
 * @version (un numéro de version ou une date)
 */
public class Controleur {
  private ICalculatriceModele modele;

  public Controleur(ICalculatriceModele pile) {
    super();
    this.modele = pile;
  }

  // Le message d'erreur pour les exceptions qui ne devraient pas arriver
  // (donc qui correspondent à des bugs de l'application). On décide de
  // ne pas faire planter l'application mais on ne DOIT PAS passer sous
  // silence le bug (sinon on ne le détectera pas ou tardivement).
  private void pleaseReport(Exception e) {
    // Signaler que ceci ne devrait pas arriver
    System.err.println("WARNING: Stack problem. Please Report.");
    e.printStackTrace();
  }

  void reactToPush(String s) {
    try {
      modele.empiler(Integer.parseInt(s));
    } catch (NumberFormatException nfe) {
      // Ceci est un comportement normal: l'utilisateur peut se tromper,
      // il ne doit alors rien se passer.
    } catch (PilePleineException e) {
      // Ceci devrait être impossible à atteindre dans l'IHM (boutons désactivé)
      // On doit donc au moins signaler le problème car c'est un bug.
      // On pourrait aussi planter (au moins en mode "test").
      pleaseReport(e);
    }
  }

  // à compléter: reactToAdd, etc
  void reactToAdd() {
    throw new RuntimeException("Pas encore implanté"); 
  }

  void reactToSub() {
    throw new RuntimeException("Pas encore implanté"); 
  }

  void reactToMul() {
    throw new RuntimeException("Pas encore implanté"); 
  }

  void reactToDiv() {
    throw new RuntimeException("Pas encore implanté"); 
  }

  void reactToClear() {
    throw new RuntimeException("Pas encore implanté"); 
  }
}
