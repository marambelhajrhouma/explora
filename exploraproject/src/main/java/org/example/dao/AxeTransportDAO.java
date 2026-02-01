package org.example.dao;

import org.example.config.DatabaseConnection;
import org.example.entities.AxeTransport;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AxeTransportDAO {

    // Ajouter une préférence transport
    public boolean addAxeTransport(AxeTransport axeTransport) {
        String sql = "INSERT INTO axe_transport (type_transport, classe, accepte_escale, tolerance_temps, budget_min, budget_max) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, axeTransport.getTypeTransport());
            pstmt.setString(2, axeTransport.getClasse());
            pstmt.setBoolean(3, axeTransport.isAccepteEscale());
            pstmt.setInt(4, axeTransport.getToleranceTemps());
            pstmt.setDouble(5, axeTransport.getBudgetMin());
            pstmt.setDouble(6, axeTransport.getBudgetMax());

            int rows = pstmt.executeUpdate();
            System.out.println("✅ Préférence transport ajoutée");
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de l'ajout : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Récupérer toutes les préférences transport
    public List<AxeTransport> getAllAxeTransports() {
        List<AxeTransport> axeTransports = new ArrayList<>();
        String sql = "SELECT * FROM axe_transport";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                AxeTransport axeTransport = new AxeTransport(
                        rs.getInt("id"),
                        rs.getString("type_transport"),
                        rs.getString("classe"),
                        rs.getBoolean("accepte_escale"),
                        rs.getInt("tolerance_temps"),
                        rs.getDouble("budget_min"),
                        rs.getDouble("budget_max")
                );
                axeTransports.add(axeTransport);
            }

            System.out.println("✅ " + axeTransports.size() + " préférences transport récupérées");

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de la récupération : " + e.getMessage());
            e.printStackTrace();
        }

        return axeTransports;
    }

    // Récupérer une préférence transport par ID
    public AxeTransport getAxeTransportById(int id) {
        String sql = "SELECT * FROM axe_transport WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new AxeTransport(
                        rs.getInt("id"),
                        rs.getString("type_transport"),
                        rs.getString("classe"),
                        rs.getBoolean("accepte_escale"),
                        rs.getInt("tolerance_temps"),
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

    // Mettre à jour une préférence transport
    public boolean updateAxeTransport(AxeTransport axeTransport) {
        String sql = "UPDATE axe_transport SET type_transport=?, classe=?, accepte_escale=?, " +
                "tolerance_temps=?, budget_min=?, budget_max=? WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, axeTransport.getTypeTransport());
            pstmt.setString(2, axeTransport.getClasse());
            pstmt.setBoolean(3, axeTransport.isAccepteEscale());
            pstmt.setInt(4, axeTransport.getToleranceTemps());
            pstmt.setDouble(5, axeTransport.getBudgetMin());
            pstmt.setDouble(6, axeTransport.getBudgetMax());
            pstmt.setInt(7, axeTransport.getId());

            int rows = pstmt.executeUpdate();
            System.out.println("✅ Préférence transport mise à jour");
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Supprimer une préférence transport
    public boolean deleteAxeTransport(int id) {
        String sql = "DELETE FROM axe_transport WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            System.out.println("✅ Préférence transport supprimée");
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}