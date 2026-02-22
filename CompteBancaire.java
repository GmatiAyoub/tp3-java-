package tp3;

public class CompteBancaire {
   
    private final int numeroCompte;
    private final Personne titulaire;
    private double solde;
    public static int nb = 0;
    
    
    
    public CompteBancaire(Personne titulaire, double soldeInitial) {
    	nb++;
        this.numeroCompte = nb;
        this.titulaire = titulaire;
        this.solde = soldeInitial;
        
    }

    
    public void verser(double montant) {
        if(montant>0) {    
    	solde += montant;}
            System.out.println("verser :  " + montant + "dinars");
    }
    public void retrait(double montant) {
    	if (montant>=0 && montant<=solde){
    		solde-=montant;}
            System.out.println("retrait : " + montant + " dinars");
    	
    }
    public void virement(CompteBancaire destinataire, double montant) {
    	if (montant>0 && montant<=solde) {
    		destinataire.solde += montant;
    		solde-=montant;
    	}
    	
        System.out.println("virement de " + montant + " dinar , envoyer a " + destinataire.numeroCompte);
    }
                
    public void afficherInfos() {
        System.out.println("infos du compte :");
        System.out.println("num compte: " + numeroCompte);
        System.out.println("solde: " + solde + " dinars");
        System.out.println("infos du titulaire");
        titulaire.afficherInfos();
        
    }

}
