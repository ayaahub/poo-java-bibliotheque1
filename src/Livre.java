public class Livre {
    private String titre;
    private String auteur ;
    private double prix;
    private static final int DUREE_EMPRUNT=14;
    private static int nbLivres=0;
    Livre( String titre , String auteur , double prix ){
        this.titre=titre;
        this.auteur=auteur;
        this.prix=prix;
        nbLivres++;
    }
    public String getTitre(){
        return titre;
    }
    public String getAuteur(){
        return auteur;
    }
    public double Getprix(){
        return prix;
    }

    public void Setprix(double prix ){
        if(prix<=0){
            throw new IllegalArgumentException("Prix invalide");
        }
        this.prix=prix;
    }
    public void Afficher(){
        System.out.println("Le titre est: "+titre);
        System.out.println("L'auteur est :"+auteur);
        System.out.println("Le prix est:"+prix);
    }
    public static int getNbLivres(){
        return nbLivres;
    }





}
