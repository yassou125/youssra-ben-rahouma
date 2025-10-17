public class TestCompte2 {
    public static void main(String[] args) {
        Compte c1 = new Compte("Ali");
        Compte c2 = new Compte("salah");

        c1.deposer(300);
        c2.deposer(700);
        c1.virerVers(100, c2);

        System.out.println("Soldes finaux ");
        c1.afficher();
        c2.afficher();
    }
}
