package org.example.dao;

import org.example.config.DatabaseConnection;
import org.example.entities.AxeActivite;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AxeActiviteDAO {

    // Ajouter une préférence activité
    public boolean addAxeActivite(AxeActivite axeActivite) {
        String sql = "INSERT INTO axe_activite (types_activite, niveau, avec_guide, avec_groupe, budget_min, budget_max) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, axeActivite.getTypesActivite());
            pstmt.setString(2, axeActivite.getNiveau());
            pstmt.setBoolean(3, axeActivite.isAvecGuide());
            pstmt.setBoolean(4, axeActivite.isAvecGroupe());
            pstmt.setDouble(5, axeActivite.getBudgetMin());
            pstmt.setDouble(6, axeActivite.getBudgetMax());

            int rows = pstmt.executeUpdate();
            System.out.println("✅ Préférence activité ajoutée");
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de l'ajout : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Récupérer toutes les préférences activité
    public List<AxeActivite> getAllAxeActivites() {
        List<AxeActivite> axeActivites = new ArrayList<>();
        String sql = "SELECT * FROM axe_activite";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                AxeActivite axeActivite = new AxeActivite(
                        rs.getInt("id"),
                        rs.getString("types_activite"),
                        rs.getString("niveau"),
                        rs.getBoolean("avec_guide"),
                        rs.getBoolean("avec_groupe"),
                        rs.getDouble("budget_min"),
                        rs.getDouble("budget_max")
                );
                axeActivites.add(axeActivite);
            }

            System.out.println("✅ " + axeActivites.size() + " préférences activité récupérées");

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de la récupération : " + e.getMessage());
            e.printStackTrace();
        }

        return axeActivites;
    }

    // Récupérer une préférence activité par ID
    public AxeActivite getAxeActiviteById(int id) {
        String sql = "SELECT * FROM axe_activite WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new AxeActivite(
                        rs.getInt("id"),
                        rs.getString("types_activite"),
                        rs.getString("niveau"),
                        rs.getBoolean("avec_guide"),
                        rs.getBoolean("avec_groupe"),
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

    // Mettre à jour une préférence activité
    public boolean updateAxeActivite(AxeActivite axeActivite) {
        String sql = "UPDATE axe_activite SET types_activite=?, niveau=?, avec_guide=?, " +
                "avec_groupe=?, budget_min=?, budget_max=? WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, axeActivite.getTypesActivite());
            pstmt.setString(2, axeActivite.getNiveau());
            pstmt.setBoolean(3, axeActivite.isAvecGuide());
            pstmt.setBoolean(4, axeActivite.isAvecGroupe());
            pstmt.setDouble(5, axeActivite.getBudgetMin());
            pstmt.setDouble(6, axeActivite.getBudgetMax());
            pstmt.setInt(7, axeActivite.getId());

            int rows = pstmt.executeUpdate();
            System.out.println("✅ Préférence activité mise à jour");
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Supprimer une préférence activité
    public boolean deleteAxeActivite(int id) {
        String sql = "DELETE FROM axe_activite WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            System.out.println("✅ Préférence activité supprimée");
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}