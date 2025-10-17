class Compte {
    int solde = 0;
    String titulaire;

    Compte(String nom) {
        titulaire = nom;
    }

    void deposer(int montant) {
        solde = solde + montant;
    }

    void retirer(int montant) {
        solde = solde - montant;
    }

    void virerVers(int montant, Compte destination) {
        this.retirer(montant);
        destination.deposer(montant);
    }

    void afficher() {
        System.out.println("Titulaire : " + titulaire + " | Solde : " + solde + " euros");
    }
}
