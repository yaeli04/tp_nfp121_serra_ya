package question4;

import question3.CalculatriceModele;
import question3.tp3.PilePleineException;
import question3.tp3.PileVideException;
import question4.pileevent.AddEvent;
import question4.pileevent.ClearEvent;
import question4.pileevent.DivEvent;
import question4.pileevent.MulEvent;
import question4.pileevent.PileEvent;
import question4.pileevent.PushEvent;
import question4.pileevent.SubEvent;

/**
 * Décrivez votre classe Controleur ici.
 *
 * @author (votre nom)
 * @version (un numéro de version ou une date)
 */
public class Controleur {
  private CalculatriceModele modele;

  public Controleur(CalculatriceModele pile) {
    super();
    this.modele = pile;
  }

  private void pleaseReport(Exception e) {
    // Signaler que ceci ne devrait pas arriver
    System.err.println("WARNING: Stack problem. Please Report.");
    e.printStackTrace();
  }

  // Ceci est la seule méthode *publique* autorisée pour la question 4
  // Vous ne devez changer ni son nom ni sa signature (sous peine de
  // faire échouer les tests).
  public void reactTo(PileEvent ev) {
    // à compléter
  }

}
