package question2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Observable;
import java.util.Stack;
import java.util.StringTokenizer;

/**
 * Classe représentant le texte et les nombres d'occurrences correspondante. Ces informations
 * doivent toujours être synchonisées.
 */
@SuppressWarnings("deprecation")
public class ModeleTexteHistorique extends Observable {

  private List<String> liste;
  private Map<String, Integer> occurrences;
  private Stack<List<String>> stk;

  public ModeleTexteHistorique(String textbrut) {
    liste = new LinkedList<String>();
    stk = new Stack<List<String>>();
    // Lecture de tous les mots de la chaîne
    StringTokenizer st = new StringTokenizer(textbrut, "[](){};, :.\n\"");
    while (st.hasMoreTokens()) {
      String unMot = st.nextToken();
      liste.add(unMot);
    }
    buildOccurrences();
  }

  private void buildOccurrences() {
    occurrences = new HashMap<String, Integer>();
    for (String s : liste) {
      Integer entier = Integer.valueOf(Collections.frequency(liste, s));
      occurrences.put(s, entier);
    }
  }

  public String getTexte() {
    return null; 
  }

  public String get(int i) {
    return liste.get(i);
  }

  public int size() {
    return liste.size();
  }

  public boolean rechercher(String mot) {
    return liste.contains(mot);
  }

  public boolean retirerIfPrefixe(String prefixe) {
    boolean resultat = false;
    // À compléter. 
    return resultat;
  }

  public Integer nbOccurrences(String mot) {
    return null; 
  }

  public void ordonneCroissant() {
    sauvegarder();
    Collections.sort(liste);
    // FIXME: only if realy changed?
    this.setChanged();
    this.notifyObservers();
  }

  public void ordonneDecroissant() {
    sauvegarder();
    Collections.sort(liste, (String s1, String s2) -> -s1.compareTo(s2));
    // FIXME: only if realy changed?
    this.setChanged();
    this.notifyObservers();
  }

  private void sauvegarder() {
    List<String> l = new ArrayList<String>();
    l.addAll(liste);
    stk.push(l);
  }

  public void annuler() {
    if (!stk.isEmpty()) {
      liste = stk.pop();
      buildOccurrences();
      this.setChanged();
      this.notifyObservers();
    }
  }
}
