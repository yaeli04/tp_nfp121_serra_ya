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

public class Controleur {

    private CalculatriceModele modele;

    public Controleur(CalculatriceModele pile) {
        super();
        this.modele = pile;
    }

    private void pleaseReport(Exception e) {
        System.err.println("WARNING: Stack problem. Please Report.");
        e.printStackTrace();
    }

    // ⭐ La seule méthode publique autorisée
    public void reactTo(PileEvent ev) {
        try {

            if (ev instanceof PushEvent pe) {
                modele.empiler(pe.value);
            }
            else if (ev instanceof AddEvent) {
                modele.add();
            }
            else if (ev instanceof SubEvent) {
                modele.sub();
            }
            else if (ev instanceof MulEvent) {
                modele.mul();
            }
            else if (ev instanceof DivEvent) {
                modele.div();
            }
            else if (ev instanceof ClearEvent) {
                modele.clear();
            }

        } catch (PileVideException | PilePleineException e) {
            // Comme dans la question 3 : on signale mais on ne plante pas
            pleaseReport(e);
        }
    }
}
