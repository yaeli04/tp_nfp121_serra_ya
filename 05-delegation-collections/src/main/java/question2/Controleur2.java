package question2;

public class Controleur2 {
  ModeleTexteHistorique modele;
  JPanelListe2 vue;

  Controleur2(ModeleTexteHistorique m, JPanelListe2 v) {
    vue = v;
    modele = m;
  }

  public String reactToRechercher(String saisie) {
    boolean res = modele.rechercher(saisie);
    // ??Integer occur = occurrences.get(saisie.getText());
    return "résultat de la recherche de : " + saisie + " -->  " + res;
  }

  public String reactToRetirer(String saisie) {
    boolean res = modele.retirerIfPrefixe(saisie);
    return "résultat du retrait de tous les éléments commençant par -->  " + saisie + " : " + res;
  }

  public String reactToOccurrences(String saisie) {
    Integer occur = modele.nbOccurrences(saisie);
    if (occur != null) return " -->  " + occur + " occurrence(s)";
    else return " -->  ??? ";
  }

  public void reactToCroissant() {
    modele.ordonneCroissant();
  }

  public void reactToDecroissant() {
    modele.ordonneDecroissant();
  }

  public void reactToannuler() {
    modele.annuler();
  }
}

