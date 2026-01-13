package com.appartement.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.CallableStatement;
import com.appartement.util.DBConnection;

public class ReservationDAO {

	public int reserverAppartement(int idAppartement, int idLocataire) {
	    int idContrat = -1;

	    try (Connection con = DBConnection.getConnection()) {
	        CallableStatement cs = con.prepareCall(
	            "{ call reserver_appartement(?, ?, ?, ?, ?) }"
	        );

	        cs.setInt(1, idAppartement);
	        cs.setInt(2, idLocataire);
	        cs.setDate(3, new java.sql.Date(System.currentTimeMillis()));
	        cs.setDate(4, new java.sql.Date(System.currentTimeMillis() + 30L*24*60*60*1000));
	        cs.setInt(5, 50000);

	        cs.execute();

	        // récupérer le dernier ID_CONTRAT
	        Statement st = con.createStatement();
	        ResultSet rs = st.executeQuery(
	            "SELECT MAX(id_contrat) FROM contrat"
	        );

	        if (rs.next()) {
	            idContrat = rs.getInt(1);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return idContrat;
	}
}
    
