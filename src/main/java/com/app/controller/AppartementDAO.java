package com.app.controller;

import java.sql.*;

import com.appartement.util.DBConnection;

public class AppartementDAO {

    public void ajouterAppartement(String numero, String adresse,
                                   int surface, double prix, String image) {

        String sql = """
            INSERT INTO appartement
            VALUES (seq_appartement.NEXTVAL, ?, ?, ?, ?, 'DISPONIBLE', ?)
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, numero);
            ps.setString(2, adresse);
            ps.setInt(3, surface);
            ps.setDouble(4, prix);
            ps.setString(5, image);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}