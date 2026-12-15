public class Roman extends Livre {
    private String genre;
    Roman(String titre , String auteur , double prix,String genre){
        super(titre,auteur,prix);
        this.genre=genre;
    }

    @Override
    public void Afficher(){
        super.Afficher();
        System.out.println("le genre est :"+genre);

    }
}
