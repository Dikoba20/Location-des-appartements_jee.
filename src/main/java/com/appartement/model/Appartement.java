package com.appartement.model;

public class Appartement {

	    private int id;
	    private String numero;
	    private String adresse;
	    private double surface;
	    private double prix;
	    private String statut;
	    private String image;

	    public Appartement(int id, String numero, String adresse,
	                       double surface, double prix, String statut, String image) {
	        this.id = id;
	        this.numero = numero;
	        this.adresse = adresse;
	        this.surface = surface;
	        this.prix = prix;
	        this.statut = statut;
	        this.image= image;
	    }

	    public int getId() { return id; }
	    public String getNumero() { return numero; }
	    public String getAdresse() { return adresse; }
	    public double getSurface() { return surface; }
	    public double getPrix() { return prix; }
	    public String getStatut() { return statut;}
	    public String getImage() { return image;}
	
}



