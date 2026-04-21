package question3;

/**
 * NFP121 TpIntroduction, Classes, Junit, soumission git.
 *
 * @version février 2006
 * @author nfp121
 * @see "java.lang.String, java.lang.Math"
 */
public class AuditeurCNAM {
  private String nom;
  private String prenom;
  private String matricule;

  // à compléter

  /**
   * Création d'un auditeur avec son nom et son prénom
   *
   * @param nom le nom de l'auditeur
   * @param prenom son prénom
   * @param matricule sur la carte d'inscription, près de la photo
   */
  public AuditeurCNAM(String nom, String prenom, String matricule) {
    this.nom = nom;
    this.prenom = prenom;
    this.matricule = matricule;
    // à compléter
  }

  /**
   * le login au Cnam : 6 premières lettres du nom suivi de la première lettre du prénom séparées de
   * '_' voir les classes prédéfines, java.lang.String : les méthodes replaceAll, toLowerCase et
   * substring java.lang.Math : la méthode min. Vous devez inférer le comportement attendu grâce aux
   * tests.
   */

  public String login() {
   // throw new RuntimeException("Pas_encore_implante"); // REMPLIR ICI
   // nom sans accents
    String nomSansAccents = nom
        .toLowerCase()
        .replaceAll("[àâä]", "a")
        .replaceAll("[éèêë]", "e")
        .replaceAll("[îï]", "i")
        .replaceAll("[ôö]", "o")
        .replaceAll("[ùûü]", "u")
        .replaceAll("[ç]", "c");

    // remplacer caractères non alphabétiques par _
    nomSansAccents = nomSansAccents.replaceAll("[^a-z]", "_");

    // 6 premières lettres
    String six = nomSansAccents.substring(0, Math.min(6, nomSansAccents.length()));

    // prénom sans accents
    String prenomSansAccents = prenom
        .toLowerCase()
        .replaceAll("[àâä]", "a")
        .replaceAll("[éèêë]", "e")
        .replaceAll("[îï]", "i")
        .replaceAll("[ôö]", "o")
        .replaceAll("[ùûü]", "u")
        .replaceAll("[ç]", "c");

    // première lettre du prénom
    String initiale = prenomSansAccents.substring(0, 1);

    return six + "_" + initiale;
}


  /**
   * lecture du nom de l'auditeur
   *
   * @return son nom
   */
  public String nom() {
    //throw new RuntimeException("Pas_encore_implante"); // REMPLIR ICI
    return nom; 
  }

  /**
   * lecture du prénom de l'auditeur
   *
   * @return son nom
   */
  public String prenom() {
   // throw new RuntimeException("Pas_encore_implante"); // REMPLIR ICI
    return prenom;
  }

  /**
   * lecture du matricule de l'auditeur
   *
   * @return son nom
   */
  public String matricule() {
    //throw new RuntimeException("Pas_encore_implante"); // REMPLIR ICI
    return matricule;
  }

  /**
   * méthode toString de la classe Object redéfinie
   *
   * @return la concaténation du nom et du prénom, séparés d'un 'blanc'
   */
  public String toString() {
    return nom() + " " + prenom() + " login : " + login();
  }
}
