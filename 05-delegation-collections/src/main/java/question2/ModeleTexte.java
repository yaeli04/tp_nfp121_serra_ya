package question2;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Observable;
import java.util.StringTokenizer;

/**
 * Classe représentant le texte et les nombres d'occurrences correspondante. Ces informations
 * doivent toujours être synchonisées.
 */
@SuppressWarnings("deprecation")
public class ModeleTexte extends Observable {

  private List<String> liste;
  private Map<String, Integer> occurrences;

 public ModeleTexte() {
    this(Chapitre2CoreJava2.CHAPITRE2);
}


  public ModeleTexte(String textbrut) {
    this.liste = new LinkedList<>();
    this.occurrences = new HashMap<>();

    StringTokenizer st = new StringTokenizer(textbrut, "[](){};, :.\n\"");
    while (st.hasMoreTokens()) {
      liste.add(st.nextToken());
    }
    buildOccurrences();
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
    Collections.sort(liste);
    // FIXME: only if realy changed?
    buildOccurrences();
    setChanged();
    notifyObservers();
}


  public void ordonneDecroissant() {
    Collections.sort(liste, (String s1, String s2) -> -s1.compareTo(s2));
    // FIXME: only if realy changed?
   buildOccurrences();
    setChanged();
    notifyObservers();
  }
}
