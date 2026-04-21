package question3;

public class TestAuditeur {
    public static void main(String[] args) {
        AuditeurCNAM a1 = new AuditeurCNAM("Dupont", "Jean", "12345");
        AuditeurCNAM a2 = new AuditeurCNAM("Éléonore", "Jean", "98765");
        AuditeurCNAM a3 = new AuditeurCNAM("O'Connor", "Léo", "55555");

        System.out.println(a1.nom());
        System.out.println(a1.prenom());
        System.out.println(a1.matricule());
        System.out.println(a1.login());

        System.out.println(a2);
        System.out.println(a3);
    }
}
