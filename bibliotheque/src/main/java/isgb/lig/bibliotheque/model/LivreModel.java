package isgb.lig.bibliotheque.model;

public class LivreModel {
    private String titre ;
    private String auteur;

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }


    public LivreModel(String titre, String auteur) {
        this.titre = titre;
        this.auteur = auteur;
    }



}
