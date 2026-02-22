package tp3;

public class TestCompte {
    public static void main(String[] args) {
        Personne personne1 = new Personne("gmati", "ahmed", "H-LIF ben arous");
        Personne personne2 = new Personne("saidaine", "med mokhtar", "morneg ben arous");
        
        CompteBancaire compte1 = new CompteBancaire(personne1, 1000);
        CompteBancaire compte2 = new CompteBancaire(personne2, 500);
        
        System.out.println("avant les operations \n");
        compte1.afficherInfos();
        compte2.afficherInfos();
        
        System.out.println("\n \n \n operation");
        
        compte1.verser(200.0);
        
        compte2.retrait(100.0);
        
        compte1.virement(compte2, 150.0);
        
        compte2.retrait(200.0);
        
        System.out.println("\n \n \n apres les operations");
        compte1.afficherInfos();
        compte2.afficherInfos();
        
    }
}