package question1;

import preliminaire.Plus;

// En héritant de VisiteurParDefaut on s'assure que cette classe
// compile, mais on perd la vérification par le compilateur qu'on a
// redéfini toutes les méthodes. Si comme ici on veut redéfinir toutes
// les méthodes visite, il est donc préférable de remplacer ce extends
// par extends VisiteurExpression.
public class VisiteurEvaluation extends VisiteurParDefaut<Integer> {
  private Contexte c;

  public VisiteurEvaluation(Contexte c) {
    this.c = c;
  }

  public Contexte contexte() {
    return c;
  }

  public Integer visite(Constante c) {
    return c.valeur();
  }
    //Compléter
   @Override
  public Integer visite(Variable v) {
    return c.lire(v.nom());
  }

  @Override
  public Integer visite(Addition a) {
    return a.op1().accepter(this) + a.op2().accepter(this);
  }

  @Override
  public Integer visite(Soustraction s) {
    return s.op1().accepter(this) - s.op2().accepter(this);
  }

  @Override
  public Integer visite(Multiplication m) {
    return m.op1().accepter(this) * m.op2().accepter(this);
  }

  @Override
  public Integer visite(Division d) {
    int denom = d.op2().accepter(this);
    if (denom == 0)
      throw new ArithmeticException("division par zero");
    return d.op1().accepter(this) / denom;
  }

  @Override
  public Integer visite(Moins m) {
    return - m.op().accepter(this);
  }

  @Override
  public Integer visite(Factoriel f) {
    int n = f.op().accepter(this);
    if (n < 0)
      throw new ArithmeticException("factoriel negatif");
    int r = 1;
    for (int i = 2; i <= n; i++)
      r *= i;
    return r;
  }
  
@Override
public Integer visite(FonctionJava f) {
    String nom = f.nom();
    Expression[] args = f.exp();

    if (nom.equals("java.lang.Math.abs")) {
        return Math.abs(args[0].accepter(this));
    }

    if (nom.equals("java.lang.Math.min")) {
        return Math.min(args[0].accepter(this), args[1].accepter(this));
    }

    throw new UnsupportedOperationException("fonction inconnue : " + nom);
}

}


