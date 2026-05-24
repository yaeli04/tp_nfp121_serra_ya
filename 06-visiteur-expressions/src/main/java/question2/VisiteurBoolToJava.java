package question2;

import question1.VisiteurExpression;

public class VisiteurBoolToJava extends VisiteurExpressionBooleenne<String> {
  private VisiteurExpression<String> ve;

  public VisiteurBoolToJava(VisiteurExpression<String> ve) {
    this.ve = ve;
  }

  @Override
  public String visite(Vrai v) {
    return "true";
  }

  @Override
  public String visite(Faux f) {
    return "false";
  }

  @Override
  public String visite(Non n) {
    return "!(" + n.bop().accepter(this) + ")";
 }

  @Override
  public String visite(Ou ou) {
    return "(" + ou.bop1().accepter(this) + " || " + ou.bop2().accepter(this) + ")";
  }

  @Override
  public String visite(Et et) {
    return "(" + et.bop1().accepter(this) + " && " + et.bop2().accepter(this) + ")";
  }

  @Override
  public String visite(Sup sup) {
    return "(" + sup.op1().accepter(ve) + " > " + sup.op2().accepter(ve) + ")";
  }

  @Override
  public String visite(Egal eg) {
    return "(" + eg.op1().accepter(ve) + " == " + eg.op2().accepter(ve) + ")";
  }

  @Override
  public String visite(Inf inf) {
    return "(" + inf.op1().accepter(ve) + " < " + inf.op2().accepter(ve) + ")";
  }

}


