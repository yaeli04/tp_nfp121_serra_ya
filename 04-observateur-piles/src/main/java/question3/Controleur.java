package question3;

import question3.tp3.PilePleineException;
import question3.tp3.PileVideException;

public class Controleur {
    private ICalculatriceModele modele;

    public Controleur(ICalculatriceModele pile) {
        super();
        this.modele = pile;
    }

    private void pleaseReport(Exception e) {
        System.err.println("WARNING: Stack problem. Please Report.");
        e.printStackTrace();
    }

    void reactToPush(String s) {
        try {
            modele.empiler(Integer.parseInt(s));
        } catch (NumberFormatException nfe) {
            // format incorrect → on ignore
        } catch (PilePleineException e) {
            pleaseReport(e);
        }
    }

    void reactToAdd() {
        try {
            modele.add();
        } catch (PileVideException | PilePleineException e) {
            pleaseReport(e);
        }
    }

    void reactToSub() {
        try {
            modele.sub();
        } catch (PileVideException | PilePleineException e) {
            pleaseReport(e);
        }
    }

    void reactToMul() {
        try {
            modele.mul();
        } catch (PileVideException | PilePleineException e) {
            pleaseReport(e);
        }
    }

    void reactToDiv() {
        try {
            modele.div();
        } catch (PileVideException | PilePleineException e) {
            pleaseReport(e);
        }
    }

    void reactToClear() {
        modele.clear();
    }
}
