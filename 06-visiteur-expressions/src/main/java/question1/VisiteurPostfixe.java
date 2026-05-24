package question1;

// En héritant de VisiteurParDefaut on s'assure que cette classe
// compile, mais on perd la vérification par le compilateur qu'on a
// redéfini toutes les méthodes. Si comme ici on veut redéfinir toutes
// les méthodes visite, il est donc préférable de remplacer ce extends
// par extends VisiteurExpression.
public class VisiteurPostfixe extends VisiteurParDefaut<String> {
  private Contexte c;

  public VisiteurPostfixe(Contexte c) {
    this.c = c;
  }

  public Contexte contexte() {
    return c;
  }

  public String visite(Constante c) {
    return Integer.toString(c.valeur());
  }
  // Compléter 
@Override
public String visite(Variable v) {
    return v.nom();
}
@Override
public String visite(Addition a) {
    return "(" + a.op1().accepter(this) + "," + a.op2().accepter(this) + ")+";
}

@Override
public String visite(Soustraction s) {
    return "(" + s.op1().accepter(this) + "," + s.op2().accepter(this) + ")-";
}

@Override
public String visite(Multiplication m) {
    return "(" + m.op1().accepter(this) + "," + m.op2().accepter(this) + ")*";
}

@Override
public String visite(Division d) {
    return "(" + d.op1().accepter(this) + "," + d.op2().accepter(this) + ")/";
}

@Override
public String visite(Moins m) {
    return "(" + m.op().accepter(this) + ")-";
}

@Override
public String visite(Factoriel f) {
    return "(" + f.op().accepter(this) + ")!";
}

@Override
public String visite(FonctionJava f) {
    // Pas utilisé dans les tests, mais on met une version correcte
    StringBuilder sb = new StringBuilder("(");
    boolean first = true;
    for (Expression e : f.exp()) {
        if (!first) sb.append(",");
        first = false;
        sb.append(e.accepter(this));
    }
    sb.append(")").append(f.nom());
    return sb.toString();
}

}
