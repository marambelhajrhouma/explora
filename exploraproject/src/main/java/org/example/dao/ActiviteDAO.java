package org.example.dao;

import org.example.config.DatabaseConnection;
import org.example.entities.Activite;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ActiviteDAO {

    // Ajouter une activité
    public boolean addActivite(Activite activite) {
        String sql = "INSERT INTO activite (nom, description, categorie, type, ville, lieu, prix, duree, image) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, activite.getNom());
            pstmt.setString(2, activite.getDescription());
            pstmt.setString(3, activite.getCategorie());
            pstmt.setString(4, activite.getType());
            pstmt.setString(5, activite.getVille());
            pstmt.setString(6, activite.getLieu());
            pstmt.setDouble(7, activite.getPrix());
            pstmt.setInt(8, activite.getDuree());
            pstmt.setString(9, activite.getImage());

            int rows = pstmt.executeUpdate();
            System.out.println("✅ Activité ajoutée : " + activite.getNom());
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de l'ajout : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Récupérer toutes les activités
    public List<Activite> getAllActivites() {
        List<Activite> activites = new ArrayList<>();
        String sql = "SELECT * FROM activite";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Activite activite = new Activite(
                        rs.getInt("id_activite"),
                        rs.getString("nom"),
                        rs.getString("description"),
                        rs.getString("categorie"),
                        rs.getString("type"),
                        rs.getString("ville"),
                        rs.getString("lieu"),
                        rs.getDouble("prix"),
                        rs.getInt("duree"),
                        rs.getString("image")
                );
                activites.add(activite);
            }

            System.out.println("✅ " + activites.size() + " activités récupérées");

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de la récupération : " + e.getMessage());
            e.printStackTrace();
        }

        return activites;
    }

    // Récupérer une activité par ID
    public Activite getActiviteById(int id) {
        String sql = "SELECT * FROM activite WHERE id_activite = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Activite(
                        rs.getInt("id_activite"),
                        rs.getString("nom"),
                        rs.getString("description"),
                        rs.getString("categorie"),
                        rs.getString("type"),
                        rs.getString("ville"),
                        rs.getString("lieu"),
                        rs.getDouble("prix"),
                        rs.getInt("duree"),
                        rs.getString("image")
                );
            }

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
        }

        return null;
    }

    // Mettre à jour une activité
    public boolean updateActivite(Activite activite) {
        String sql = "UPDATE activite SET nom=?, description=?, categorie=?, type=?, " +
                "ville=?, lieu=?, prix=?, duree=?, image=? WHERE id_activite=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, activite.getNom());
            pstmt.setString(2, activite.getDescription());
            pstmt.setString(3, activite.getCategorie());
            pstmt.setString(4, activite.getType());
            pstmt.setString(5, activite.getVille());
            pstmt.setString(6, activite.getLieu());
            pstmt.setDouble(7, activite.getPrix());
            pstmt.setInt(8, activite.getDuree());
            pstmt.setString(9, activite.getImage());
            pstmt.setInt(10, activite.getIdActivite());

            int rows = pstmt.executeUpdate();
            System.out.println("✅ Activité mise à jour");
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Supprimer une activité
    public boolean deleteActivite(int id) {
        String sql = "DELETE FROM activite WHERE id_activite = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            System.out.println("✅ Activité supprimée");
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}