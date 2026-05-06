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
  private Stack<List<String>> historique;

 public ModeleTexteHistorique(String textbrut) {
    this.liste = new LinkedList<>();
    this.occurrences = new HashMap<>();
    this.historique = new Stack<>();

    StringTokenizer st = new StringTokenizer(textbrut, "[](){};, :.\n\"");
    while (st.hasMoreTokens()) {
        liste.add(st.nextToken());
    }

    buildOccurrences();
}

public ModeleTexteHistorique() {
    this("you are the best Java there is you are the best");
}


  private void buildOccurrences() {
    occurrences.clear();
    for (String s : liste) {
        occurrences.put(s, occurrences.getOrDefault(s, 0) + 1);
    }
}
 public String getTexte() {
    return liste.toString();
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
    boolean modif = false;

    Iterator<String> it = liste.iterator();
    while (it.hasNext()) {
        String mot = it.next();
        if (mot.startsWith(prefixe)) {
            if (!modif) sauvegarder();  
            it.remove();
            modif = true;
        }
    }

    if (modif) {
        buildOccurrences();
        setChanged();
        notifyObservers();
    }

    return modif;
}


  public Integer nbOccurrences(String mot) {
    return occurrences.getOrDefault(mot, 0);
  }

  public void ordonneCroissant() {
    sauvegarder();
    Collections.sort(liste);
    // FIXME: only if realy changed?
    buildOccurrences();
    setChanged();
    notifyObservers();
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
    historique.push(l);
  }

  public void annuler() {
    if (!historique.isEmpty()) {
      liste = historique.pop();
      buildOccurrences();
      this.setChanged();
      this.notifyObservers();
    }
  }
}