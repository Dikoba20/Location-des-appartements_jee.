package com.appartement.dao;

import java.sql.Connection;
import java.sql.CallableStatement;
import com.appartement.util.DBConnection;

public class PaiementDAO {

    public void payer(int idReservation, double montant, String methode) {
        try (Connection conn = DBConnection.getConnection()) {

            CallableStatement cs =
                conn.prepareCall("{call ajouter_paiement(?, ?, ?)}");

            cs.setInt(1, idReservation);
            cs.setDouble(2, montant);
            cs.setString(3, methode);
            cs.execute();

            System.out.println("✅ Paiement effectué");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
