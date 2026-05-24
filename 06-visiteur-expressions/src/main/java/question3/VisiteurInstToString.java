package question3;

import question1.*;
import question2.*;

/** Visisteur d'instruction, chaque classe concrète possède une implémentation de la visite */
public class VisiteurInstToString extends VisiteurInstruction<String> {

  private VisiteurExpression<String> vi;
  private VisiteurExpressionBooleenne<String> vb;

  /**
   * Création d'un visiteur d'instructions
   *
   * @param vi le visiteur d'expressions arithmétiques
   * @param vb le visiteur d'expression booléennes
   */
  public VisiteurInstToString(
      VisiteurExpression<String> vi, VisiteurExpressionBooleenne<String> vb) {
    this.vi = vi;
    this.vb = vb;
  }

  /**
   * obtention du contexte, ici celui du visiteur d'expression arithmétiques
   *
   * @return le contexte ici de vi(le visiteur d'expression)
   */
  public Contexte contexte() {
    return this.vi.contexte();
  }

  /**
   * Visite d'une instance de la classe Affectation.
   *
   * @param a une affectation
   * @return a := exp
   */


public String visite(Affectation a) {
    return a.v().nom() + " := " + a.exp().accepter(vi);
}

  /**
   * Visiste d'une séquence seq(I1,I2) <br>
   *
   * @param seq une séquence
   * @return i1;i2
   */

public String visite(Sequence s) {
    return s.i1().accepter(this)
         + " ; "
         + s.i2().accepter(this);
}

public String visite(Selection s) {
    if (s.i2() == null) {
        return "si " +
               s.cond().accepter(vb) +
               " alors " +
               s.i1().accepter(this) +
               " fsi";
    }

    return "si " +
           s.cond().accepter(vb) +
           " alors " +
           s.i1().accepter(this) +
           " sinon " +
           s.i2().accepter(this) +
           " fsi";
}

public String visite(TantQue tq) {
    return "tantque " +
           tq.cond().accepter(vb) +
           " faire " +
           tq.i1().accepter(this) +
           " ftq";
}

public String visite(Pour pour) {
    return "pour ( " +
           pour.init().accepter(this) +
           " , " +
           pour.cond().accepter(vb) +
           " , " +
           pour.inc().accepter(this) +
           " ) " +
           pour.i1().accepter(this) +
           " fpour";
}

public String visite(Afficher a) {
    return "afficher ( " + a.exp().accepter(vi) + " )";
}

public String visite(Assertion a) {
    return "assertion( " + a.cond().accepter(vb) + " )";
}

public String visite(Vide v) {
   return "vide";
  }

public String visite(AppelJava a) {
    StringBuilder sb = new StringBuilder();

    sb.append("appelJava ")
    .append(a.nom())
    .append("(");

    Expression[] exps = a.exp();
    for (int i = 0; i < exps.length; i++) {
    sb.append(exps[i].accepter(vi));
    if (i < exps.length - 1) sb.append(", ");
   }

    sb.append(")");

    return sb.toString();
    }

}
