package com.appartement.dao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.appartement.model.Appartement;
import com.appartement.util.OracleConnection;

public class AppartementDAO {

    public void ajouterAppartement(Appartement a) {

        String sql = """
            INSERT INTO appartement
            VALUES (?, ?, ?, ?, ?, ?)
        """;

        try (Connection con = OracleConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, a.getId());
            ps.setString(2, a.getNumero());
            ps.setString(3, a.getAdresse());
            ps.setDouble(4, a.getSurface());
            ps.setDouble(5, a.getPrix());
            ps.setString(6, a.getStatut());

            ps.executeUpdate();
            System.out.println("✅ Appartement ajouté");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Appartement> listerAppartements() {

        List<Appartement> liste = new ArrayList<>();

        String sql = "SELECT * FROM appartement";

        try (Connection con = OracleConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                liste.add(new Appartement(
                    rs.getInt("id_appartement"),
                    rs.getString("numero"),
                    rs.getString("adresse"),
                    rs.getDouble("surface"),
                    rs.getDouble("prix"),
                    rs.getString("statut"), sql
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return liste;
    }
}

