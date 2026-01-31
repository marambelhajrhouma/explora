package org.example.dao;

import org.example.config.DatabaseConnection;
import org.example.entities.Activite;
import org.example.entities.Planning;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class PlanningDAO {

    private ActiviteDAO activiteDAO = new ActiviteDAO();

    // Ajouter un planning
    public boolean addPlanning(Planning planning) {
        String sql = "INSERT INTO planning (id_activite, date_activite, heure_debut, heure_fin) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, planning.getIdActivite());
            pstmt.setDate(2, Date.valueOf(planning.getDateActivite()));
            pstmt.setTime(3, Time.valueOf(planning.getHeureDebut()));
            pstmt.setTime(4, Time.valueOf(planning.getHeureFin()));

            int rows = pstmt.executeUpdate();
            System.out.println("✅ Planning ajouté");
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Récupérer tous les plannings avec leurs activités
    public List<Planning> getAllPlannings() {
        List<Planning> plannings = new ArrayList<>();
        String sql = "SELECT * FROM planning";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Planning planning = new Planning(
                        rs.getInt("id_planning"),
                        rs.getInt("id_activite"),
                        rs.getDate("date_activite").toLocalDate(),
                        rs.getTime("heure_debut").toLocalTime(),
                        rs.getTime("heure_fin").toLocalTime()
                );

                // Récupérer l'activité associée
                Activite activite = activiteDAO.getActiviteById(planning.getIdActivite());
                planning.setActivite(activite);

                plannings.add(planning);
            }

            System.out.println("✅ " + plannings.size() + " plannings récupérés");

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
        }

        return plannings;
    }

    // Supprimer un planning
    public boolean deletePlanning(int id) {
        String sql = "DELETE FROM planning WHERE id_planning = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            System.out.println("✅ Planning supprimé");
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}