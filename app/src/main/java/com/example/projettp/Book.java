package com.example.projettp;

public class Book {

    private int id;
    private String titre;
    private String auteur;
    private int pagesTotal;
    private int pagesLues;
    private String statut;
    private String description;

    public Book(
            int id,
            String titre,
            String auteur,
            int pagesTotal,
            int pagesLues,
            String statut,
            String description) {

        this.id = id;
        this.titre = titre;
        this.auteur = auteur;
        this.pagesTotal = pagesTotal;
        this.pagesLues = pagesLues;
        this.statut = statut;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public int getPagesTotal() {
        return pagesTotal;
    }

    public int getPagesLues() {
        return pagesLues;
    }

    public String getStatut() {
        return statut;
    }

    public String getDescription() {
        return description;
    }
}