package question3;

import question1.*;
import question2.*;

/** */
public class VisiteurInstToJava extends VisiteurInstruction<String> {
  private static final int TAB = 2;
  private static final String lineSeparator = System.getProperties().getProperty("line.separator");

  private VisiteurExpression<String> vi;
  private VisiteurExpressionBooleenne<String> vb;

  // Pour gérer l'indentation dans le code généré. Vous pouvez l'ignorer.
  private int tabulations;

  /**
   * Création d'un visiteur d'instructions
   *
   * @param vi le visiteur d'expressions arithmétiques
   * @param vb le visiteur d'expression booléennes
   * @param tabulations tabulations initiales
   */
  public VisiteurInstToJava(
      VisiteurExpression<String> vi, VisiteurExpressionBooleenne<String> vb, int tabulations) {
    this.vi = vi;
    this.vb = vb;
    this.tabulations = tabulations;
  }

  /**
   * Création d'un visiteur d'instructions
   *
   * @param vi le visiteur d'expressions arithmétiques
   * @param vb le visiteur d'expression booléennes
   */
  public VisiteurInstToJava(VisiteurExpression<String> vi, VisiteurExpressionBooleenne<String> vb) {
    this.vi = vi;
    this.vb = vb;
    this.tabulations = 0;
  }

  /**
   * obtention du contexte, ici celui du visiteur d'expression arithmétiques
   *
   * @return le contexte ici de vi(le visiteur d'expression)
   */
  public Contexte contexte() {
    return this.vi.contexte();
  }

   private String tab() {
        return " ".repeat(tabulations);
  }
  /**
   * Visite d'une instance de la classe Affectation.
   *
   * @param a une affectation
   * @return a := exp
   */
  public String visite(Affectation a) {
    return tab() + a.v().nom() + " = " + a.exp().accepter(vi) + ";" + lineSeparator;
  }

  /**
   * Visiste d'une séquence seq(I1,I2) <br>
   *
   * @param seq une séquence
   * @return i1;i2
   */
  public String visite(Sequence seq) {
    return seq.i1().accepter(this) + seq.i2().accepter(this);
  }

  public String visite(Selection sel) {
      StringBuilder sb = new StringBuilder();

        sb.append(tab())
          .append("if (")
          .append(sel.cond().accepter(vb))
          .append(") {")
          .append(lineSeparator);

        tabulations += TAB;
        sb.append(sel.i1().accepter(this));
        tabulations -= TAB;
         if (sel.i2() != null) {
            sb.append(tab()).append("} else {").append(lineSeparator);
            tabulations += TAB;
            sb.append(sel.i2().accepter(this));
            tabulations -= TAB;
        }

        sb.append(tab()).append("}").append(lineSeparator);

        return sb.toString();
    }

@Override
public String visite(TantQue tq) {
    StringBuilder sb = new StringBuilder();

    sb.append(tab())
      .append("while (")
      .append(tq.cond().accepter(vb))
      .append(") {")
      .append(lineSeparator);

    tabulations += TAB;
    sb.append(tq.i1().accepter(this));
    tabulations -= TAB;

    sb.append(tab()).append("}").append(lineSeparator);

    return sb.toString();
}

@Override
public String visite(Pour p) {
    String init = p.init().accepter(this).trim();
    init = init.substring(0, init.length() - 1); // enlever le ;

    String inc = p.inc().accepter(this).trim();
    inc = inc.substring(0, inc.length() - 1); // enlever le ;

    StringBuilder sb = new StringBuilder();

    sb.append(tab())
      .append("for (")
      .append(init)
      .append("; ")
      .append(p.cond().accepter(vb))
      .append("; ")
      .append(inc)
      .append(") {")
      .append(lineSeparator);

    tabulations += TAB;
    sb.append(p.i1().accepter(this));
    tabulations -= TAB;

    sb.append(tab()).append("}").append(lineSeparator);

    return sb.toString();
}


  public String visite(Afficher a) {
     return tab() + "System.out.println(" + a.exp().accepter(vi) + ");" + lineSeparator;
  }

  public String visite(Assertion a) {
   return tab() + "assert " + a.cond().accepter(vb) + ";" + lineSeparator;
  }

  public String visite(AppelJava a) {
 StringBuilder sb = new StringBuilder();

        sb.append(tab())
          .append("Math.")
          .append(a.nom())
          .append("(");

        Expression[] exps = a.exp();
        for (int i = 0; i < exps.length; i++) {
            sb.append(exps[i].accepter(vi));
            if (i < exps.length - 1) sb.append(", ");
        }

        sb.append(");").append(lineSeparator);

        return sb.toString();
  }

  public String visite(Vide v) {
     return tab() + ";" + lineSeparator;
  }
}
