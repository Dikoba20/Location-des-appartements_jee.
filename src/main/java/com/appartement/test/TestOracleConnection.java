package com.appartement.test;

import com.appartement.dao.ReservationDAO;
import com.appartement.dao.PaiementDAO;

public class TestOracleConnection {

	public static void main(String[] args) {

	    ReservationDAO rdao = new ReservationDAO();
	    int idContrat = rdao.reserverAppartement(1, 1);

	    if (idContrat > 0) {
	        PaiementDAO pdao = new PaiementDAO();
	        pdao.payer(idContrat, 50000, "Bankily");
	    } else {
	        System.out.println("Erreur : contrat non créé");
	    
	    }	       

	}
}
