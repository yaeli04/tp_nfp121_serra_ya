package question3;

import question1.*;
import question2.*;

/** Visisteur d'instruction, chaque classe concrète possède une implémentation de la visite */
public class VisiteurInstEvaluation extends VisiteurInstruction<Contexte> {

  private VisiteurExpression<Integer> vi;
  private VisiteurExpressionBooleenne<Boolean> vb;

  /**
   * Création d'un visiteur d'instructions
   *
   * @param vi le visiteur d'expressions arithmétiques
   * @param vb le visiteur d'expression booléennes
   */
  public VisiteurInstEvaluation(
      VisiteurExpression<Integer> vi, VisiteurExpressionBooleenne<Boolean> vb) {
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
   * <p>l'affectation, X = Exp, Exp est une expression arithmétique <br>
   * <code>
   *
   *     M,Exp -interprete-> N       <br>
   * ________________________________<br>
   * M, X = Exp -interprete-> M[X]=N <br>
   * </code>
   *
   * @param a une affectation
   * @return la mémoire résultante
   */
  public Contexte visite(Affectation a) {
   int valeur = a.exp().accepter(vi);
   contexte().ecrire(a.v().nom(), valeur);
   return contexte();
  }

  /**
   * Visite d'une séquence seq(I1,I2) <br>
   * <code>
   *
   *    M,I1 -interprete-> M1        <br>
   *    M1,I2 -interprete-> M2       <br>
   * ________________________________<br>
   *    M,seq(I,I2)-interprete-> M2  <br>
   * </code>
   *
   * @param seq une séquence
   * @return la mémoire résultante
   */
  public Contexte visite(Sequence seq) {
      seq.i1().accepter(this);
        seq.i2().accepter(this);
        return contexte();
  }

  /**
   * Visiste d'une sélection si (Bexp) alors I1 sinon I2 fsi <br>
   * ou si (Bexp) alors I1 fsi <br>
   * <code>
   *
   *      M,Bexp-interprete-> vrai             <br>
   *      M,I1 -interprete-> M1                <br>
   * _________________________________________ <br>
   * M,si(Bexp)alorsI1 sinon I2-interprete-> M1<br>
   *
   *      M,Bexp -interprete-> faux            <br>
   *      M,I2 -interprete-> M2                <br>
   * __________________________________________<br>
   * M,si(Bexp)alorsI1 sinon I2-interprete->M2 <br>
   * </code>
   *
   * @param sel une sélection
   * @return la mémoire résultante
   */
  public Contexte visite(Selection sel) {
    boolean cond = sel.cond().accepter(vb);
        if (cond) {
            sel.i1().accepter(this);
        } else if (sel.i2() != null) {
            sel.i2().accepter(this);
        }
        return contexte();
    }

  /**
   * La boucle tantque(Bexp,I1)<br>
   * <code>
   *
   *     M,Bexp -interprete->faux              <br>
   * _________________________________________ <br>
   * M,tantque(Bexp) faire I1-interprete-> M   <br>
   * <br>
   * M,Bexp -interprete-> vrai                          <br>
   * M,seq(I1,tantque(Bexp)faire I1)-interprete-> M1    <br>
   * ___________________________________________________<br>
   * M,tantque(Bexp)faire I1-interprete-> M1
   * </code>
   *
   * @param tq une itération de la classe tantque
   * @return la mémoire résultante
   */
public Contexte visite(TantQue tq) {
    if (!tq.cond().accepter(vb)) {
        return contexte();
    }
    new Sequence(tq.i1(), tq).accepter(this);
    return contexte();
}

  /**
   * La boucle pour(init,Bexp,inc)I1<br>
   * <code>
   * M,seq(init,tantque(Bexp)seq(I1,inc))-visite->faux <br>
   * _____________________________________________________ <br>
   * M,pour(init,Bexp,inc) faire I1-visite-> M         <br>
   * </code>
   *
   * @param pour une itération de la classe Pour
   * @return la mémoire résultante
   */
  
public Contexte visite(Pour p) {
    Instruction desugared =
        new Sequence(
            p.init(),
            new TantQue(
                p.cond(),
                new Sequence(p.i1(), p.inc())
            )
        );

    desugared.accepter(this);
    return contexte();
}

  /**
   * L'affichage<br>
   * <code>
   *
   *    M,Exp-visite-> n                              <br>
   * ________________________________System.out.println(n)<br>
   * M,afficher(Exp)-visite-> M
   * </code>
   *
   * @param a une instruction d'affichage d'une expression arithmétique
   * @return la mémoire intacte
   */
  public Contexte visite(Afficher a) {
    int valeur = a.exp().accepter(vi);
        System.out.println(valeur);
        return contexte();
    }
  /**
   * Une assertion, si celle-ci échoue une exception est levée, emploi de la clause <a
   * href=http://java.sun.com/j2se/1.5.0/docs/guide/language/assert.html>assert</a> Expr ;
   *
   * @param a une assertion
   * @return la mémoire intacte
   * @throws une exception AssertionError
   */
  public Contexte visite(Assertion a) {
    boolean ok = a.cond().accepter(vb);
        if (!ok) {
            throw new AssertionError("Assertion échouée : " + a);
        }
        return contexte();
    }

  /**
   * Un appel d'une méthode statiques de Java,
   *
   * @param a undescription d'un appel de java, nom, et paramètres (: des entiers)
   * @return la mémoire éventuellement modifiée ?
   */
  @Override
  public Contexte visite(AppelJava a) {
    try {
        // Évaluer les arguments
     Expression[] exps = a.exp();
     Object[] args = new Object[exps.length];
     Class<?>[] types = new Class<?>[exps.length];

     for (int i = 0; i < exps.length; i++) {
     args[i] = exps[i].accepter(vi);  // valeur entière
     types[i] = int.class;            // tous les paramètres sont des int
    }
    // Appel d'une méthode statique de java.lang.Math
    java.lang.reflect.Method m = Math.class.getMethod(a.nom(), types);
    m.invoke(null, args);

    } catch (Exception e) {
        throw new RuntimeException("Erreur dans AppelJava : " + a.nom(), e);
    }

    return contexte();
}

  public Contexte visite(Vide v) {
    return contexte();
  }
}
