package com.appartement.test;

import com.appartement.dao.ReservationDAO;
import com.appartement.dao.PaiementDAO;

public class TestProcedure {

    public static void main(String[] args) {

        ReservationDAO rdao = new ReservationDAO();
        rdao.reserverAppartement(1, 1);

        PaiementDAO pdao = new PaiementDAO();
        pdao.payer(1, 50000, "Bankily");
    }
}
