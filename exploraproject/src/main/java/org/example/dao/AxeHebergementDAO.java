package org.example.dao;

import org.example.config.DatabaseConnection;
import org.example.entities.AxeHebergement;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AxeHebergementDAO {

    // Ajouter une préférence hébergement
    public boolean addAxeHebergement(AxeHebergement axeHebergement) {
        String sql = "INSERT INTO axe_hebergement (type_hebergement, categorie_hotel, nombre_de_chambre, " +
                "accepte_colocation, services, budget_min, budget_max) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, axeHebergement.getTypeHebergement());
            pstmt.setString(2, axeHebergement.getCategorieHotel());
            pstmt.setInt(3, axeHebergement.getNombreDeChambre());
            pstmt.setBoolean(4, axeHebergement.isAccepteColocation());
            pstmt.setString(5, axeHebergement.getServices());
            pstmt.setDouble(6, axeHebergement.getBudgetMin());
            pstmt.setDouble(7, axeHebergement.getBudgetMax());

            int rows = pstmt.executeUpdate();
            System.out.println("✅ Préférence hébergement ajoutée");
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de l'ajout : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Récupérer toutes les préférences hébergement
    public List<AxeHebergement> getAllAxeHebergements() {
        List<AxeHebergement> axeHebergements = new ArrayList<>();
        String sql = "SELECT * FROM axe_hebergement";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                AxeHebergement axeHebergement = new AxeHebergement(
                        rs.getInt("id"),
                        rs.getString("type_hebergement"),
                        rs.getString("categorie_hotel"),
                        rs.getInt("nombre_de_chambre"),
                        rs.getBoolean("accepte_colocation"),
                        rs.getString("services"),
                        rs.getDouble("budget_min"),
                        rs.getDouble("budget_max")
                );
                axeHebergements.add(axeHebergement);
            }

            System.out.println("✅ " + axeHebergements.size() + " préférences hébergement récupérées");

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de la récupération : " + e.getMessage());
            e.printStackTrace();
        }

        return axeHebergements;
    }

    // Récupérer une préférence hébergement par ID
    public AxeHebergement getAxeHebergementById(int id) {
        String sql = "SELECT * FROM axe_hebergement WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new AxeHebergement(
                        rs.getInt("id"),
                        rs.getString("type_hebergement"),
                        rs.getString("categorie_hotel"),
                        rs.getInt("nombre_de_chambre"),
                        rs.getBoolean("accepte_colocation"),
                        rs.getString("services"),
                        rs.getDouble("budget_min"),
                        rs.getDouble("budget_max")
                );
            }

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
        }

        return null;
    }

    // Mettre à jour une préférence hébergement
    public boolean updateAxeHebergement(AxeHebergement axeHebergement) {
        String sql = "UPDATE axe_hebergement SET type_hebergement=?, categorie_hotel=?, nombre_de_chambre=?, " +
                "accepte_colocation=?, services=?, budget_min=?, budget_max=? WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, axeHebergement.getTypeHebergement());
            pstmt.setString(2, axeHebergement.getCategorieHotel());
            pstmt.setInt(3, axeHebergement.getNombreDeChambre());
            pstmt.setBoolean(4, axeHebergement.isAccepteColocation());
            pstmt.setString(5, axeHebergement.getServices());
            pstmt.setDouble(6, axeHebergement.getBudgetMin());
            pstmt.setDouble(7, axeHebergement.getBudgetMax());
            pstmt.setInt(8, axeHebergement.getId());

            int rows = pstmt.executeUpdate();
            System.out.println("✅ Préférence hébergement mise à jour");
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Supprimer une préférence hébergement
    public boolean deleteAxeHebergement(int id) {
        String sql = "DELETE FROM axe_hebergement WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            System.out.println("✅ Préférence hébergement supprimée");
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}