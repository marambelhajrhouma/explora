package org.example.dao;

import org.example.config.DatabaseConnection;
import org.example.entities.AxeVoyage;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AxeVoyageDAO {

    // Ajouter une préférence voyage
    public boolean addAxeVoyage(AxeVoyage axeVoyage) {
        String sql = "INSERT INTO axe_voyage (types_voyages, destinations, saisons_preferees, duree, budget_min, budget_max, client_id) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, axeVoyage.getTypesVoyages());
            pstmt.setString(2, axeVoyage.getDestinations());
            pstmt.setString(3, axeVoyage.getSaisonsPreferees());
            pstmt.setInt(4, axeVoyage.getDuree());
            pstmt.setDouble(5, axeVoyage.getBudgetMin());
            pstmt.setDouble(6, axeVoyage.getBudgetMax());
            pstmt.setInt(7, axeVoyage.getClientId());

            int rows = pstmt.executeUpdate();
            System.out.println("✅ Préférence voyage ajoutée pour client ID: " + axeVoyage.getClientId());
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de l'ajout : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Récupérer toutes les préférences voyage
    public List<AxeVoyage> getAllAxeVoyages() {
        List<AxeVoyage> axeVoyages = new ArrayList<>();
        String sql = "SELECT * FROM axe_voyage";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                AxeVoyage axeVoyage = new AxeVoyage(
                        rs.getInt("id"),
                        rs.getString("types_voyages"),
                        rs.getString("destinations"),
                        rs.getString("saisons_preferees"),
                        rs.getInt("duree"),
                        rs.getDouble("budget_min"),
                        rs.getDouble("budget_max"),
                        rs.getInt("client_id")
                );
                axeVoyages.add(axeVoyage);
            }

            System.out.println("✅ " + axeVoyages.size() + " préférences voyage récupérées");

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de la récupération : " + e.getMessage());
            e.printStackTrace();
        }

        return axeVoyages;
    }

    // Récupérer une préférence voyage par ID
    public AxeVoyage getAxeVoyageById(int id) {
        String sql = "SELECT * FROM axe_voyage WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new AxeVoyage(
                        rs.getInt("id"),
                        rs.getString("types_voyages"),
                        rs.getString("destinations"),
                        rs.getString("saisons_preferees"),
                        rs.getInt("duree"),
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

    // Mettre à jour une préférence voyage
    public boolean updateAxeVoyage(AxeVoyage axeVoyage) {
        String sql = "UPDATE axe_voyage SET types_voyages=?, destinations=?, saisons_preferees=?, " +
                "duree=?, budget_min=?, budget_max=? WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, axeVoyage.getTypesVoyages());
            pstmt.setString(2, axeVoyage.getDestinations());
            pstmt.setString(3, axeVoyage.getSaisonsPreferees());
            pstmt.setInt(4, axeVoyage.getDuree());
            pstmt.setDouble(5, axeVoyage.getBudgetMin());
            pstmt.setDouble(6, axeVoyage.getBudgetMax());
            pstmt.setInt(7, axeVoyage.getId());

            int rows = pstmt.executeUpdate();
            System.out.println("✅ Préférence voyage mise à jour");
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Supprimer une préférence voyage
    public boolean deleteAxeVoyage(int id) {
        String sql = "DELETE FROM axe_voyage WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            System.out.println("✅ Préférence voyage supprimée");
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}

    // Récupérer les préférences voyage d'un client spécifique
    public List<AxeVoyage> getAxeVoyagesByClientId(int clientId) {
        List<AxeVoyage> axeVoyages = new ArrayList<>();
        String sql = "SELECT * FROM axe_voyage WHERE client_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, clientId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                AxeVoyage axeVoyage = new AxeVoyage(
                        rs.getInt("id"),
                        rs.getString("types_voyages"),
                        rs.getString("destinations"),
                        rs.getString("saisons_preferees"),
                        rs.getInt("duree"),
                        rs.getDouble("budget_min"),
                        rs.getDouble("budget_max"),
                        rs.getInt("client_id")
                );
                axeVoyages.add(axeVoyage);
            }

            System.out.println("✅ " + axeVoyages.size() + " préférences voyage pour client ID: " + clientId + " récupérées");

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de la récupération : " + e.getMessage());
            e.printStackTrace();
        }

        return axeVoyages;
    }