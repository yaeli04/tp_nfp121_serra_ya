package question3;

import java.util.Observable;
import question3.tp3.PileI;
import question3.tp3.Pile2;
import question3.tp3.PilePleineException;
import question3.tp3.PileVideException;

@SuppressWarnings("deprecation")
public class CalculatriceModele extends Observable implements PileI<Integer>, ICalculatriceModele {

    private PileI<Integer> pile;

    public CalculatriceModele(PileI<Integer> pile) {
        super();
        this.pile = pile;
    }

    public CalculatriceModele() {
        this(new Pile2<>());
    }

    private void notifier() {
        setChanged();
        notifyObservers();
    }

    @Override
    public void empiler(Integer o) throws PilePleineException {
        pile.empiler(o);
        notifier();
    }

    @Override
    public Integer depiler() throws PileVideException {
        Integer x = pile.depiler();
        notifier();
        return x;
    }

    @Override
    public Integer sommet() throws PileVideException {
        return pile.sommet();
    }

    @Override
    public int capacite() {
        return pile.capacite();
    }

    @Override
    public int taille() {
        return pile.taille();
    }

    @Override
    public boolean estVide() {
        return pile.estVide();
    }

    @Override
    public boolean estPleine() {
        return pile.estPleine();
    }

    @Override
    public String toString() {
        return pile.toString();
    }

    // ⭐ Correction : ajout de throws PilePleineException
    @Override
    public void add() throws PileVideException, PilePleineException {
        if (pile.taille() < 2) return;
        int x = pile.depiler();
        int y = pile.depiler();
        pile.empiler(y + x);
        notifier();
    }

    // ⭐ Correction : ajout de throws PilePleineException
    @Override
    public void sub() throws PileVideException, PilePleineException {
        if (pile.taille() < 2) return;
        int x = pile.depiler();
        int y = pile.depiler();
        pile.empiler(y - x);
        notifier();
    }

    // ⭐ Correction : ajout de throws PilePleineException
    @Override
    public void mul() throws PileVideException, PilePleineException {
        if (pile.taille() < 2) return;
        int x = pile.depiler();
        int y = pile.depiler();
        pile.empiler(y * x);
        notifier();
    }

    // ⭐ Correction : ajout de throws PilePleineException
    @Override
    public void div() throws PileVideException, PilePleineException {
        if (pile.taille() < 2) return;

        int x = pile.depiler();
        if (x == 0) {
            pile.empiler(x);
            return;
        }

        int y = pile.depiler();
        pile.empiler(y / x);
        notifier();
    }

    @Override
    public void clear() {
        while (!pile.estVide()) {
            try {
                pile.depiler();
            } catch (PileVideException e) {
                break;
            }
        }
        notifier();
    }
}
