public class Main {
    public static void main(String[] args) {
        Livre l1 = new Livre("boite a merveilles", "ahmed sefrioui", 60);
        Livre L2 = new Livre("les mesirables", "Victor hugo", 80);
        l1.Afficher();
        L2.Afficher();
        System.out.println("le nombre des livres est :" + Livre.getNbLivres());
        Roman R1 = new Roman("supercool", "jean pierre", 60, "fantastique");
        R1.Afficher();
        Livre[] livres = new Livre[2];
        livres[0] = new Livre("il est court", "victor hugo", 60);
        livres[1] = new Roman("la ficelle", "jean pierre", 60, "recit");
        for (int i = 0; i < livres.length; i++) {
            livres[i].Afficher();
        }
        System.out.println("Total : " + total(livres));
    }

    public static double total(Livre[] livres) {
        double S = 0;
        for (int i = 0; i < livres.length; i++) {
            S += livres[i].Getprix();
        }
        return S;
    }
}
