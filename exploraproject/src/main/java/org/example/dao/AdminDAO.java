package org.example.dao;

import org.example.config.DatabaseConnection;
import org.example.entities.Admin;
import org.example.entities.Role;
import org.example.entities.Statut;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminDAO {

    // Ajouter un admin
    public boolean addAdmin(Admin admin) {
        String sql = "INSERT INTO admin (utilisateur_id, type) VALUES (?, ?)";

        try (Connection conn = DatabaseConnection.getConnection()) {
            // D'abord ajouter l'utilisateur de base
            UtilisateurDAO utilisateurDAO = new UtilisateurDAO();
            if (utilisateurDAO.addUtilisateur(admin)) {
                // Récupérer l'ID généré
                String getIdSql = "SELECT id FROM utilisateur WHERE email = ?";
                try (PreparedStatement getIdStmt = conn.prepareStatement(getIdSql)) {
                    getIdStmt.setString(1, admin.getEmail());
                    ResultSet rs = getIdStmt.executeQuery();
                    
                    if (rs.next()) {
                        int utilisateurId = rs.getInt("id");
                        admin.setId(utilisateurId);
                        
                        // Ajouter les données spécifiques à l'admin
                        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                            pstmt.setInt(1, utilisateurId);
                            pstmt.setString(2, admin.getType());
                            
                            int rows = pstmt.executeUpdate();
                            System.out.println("✅ Admin ajouté : " + admin.getNom() + " " + admin.getPrenom());
                            return rows > 0;
                        }
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de l'ajout admin : " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

    // Récupérer tous les admins
    public List<Admin> getAllAdmins() {
        List<Admin> admins = new ArrayList<>();
        String sql = "SELECT u.*, a.type FROM utilisateur u INNER JOIN admin a ON u.id = a.utilisateur_id";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Admin admin = new Admin(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("email"),
                        rs.getString("mot_de_passe"),
                        rs.getInt("telephone"),
                        Role.valueOf(rs.getString("role")),
                        Statut.valueOf(rs.getString("statut")),
                        rs.getBoolean("est_verifie"),
                        rs.getTimestamp("date_creation").toLocalDateTime(),
                        rs.getString("nationalite"),
                        rs.getString("photo_de_profil"),
                        rs.getString("bio"),
                        rs.getString("type")
                );
                admins.add(admin);
            }

            System.out.println("✅ " + admins.size() + " admins récupérés");

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de la récupération : " + e.getMessage());
            e.printStackTrace();
        }

        return admins;
    }

    // Récupérer un admin par ID
    public Admin getAdminById(int id) {
        String sql = "SELECT u.*, a.type FROM utilisateur u INNER JOIN admin a ON u.id = a.utilisateur_id WHERE u.id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Admin(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("email"),
                        rs.getString("mot_de_passe"),
                        rs.getInt("telephone"),
                        Role.valueOf(rs.getString("role")),
                        Statut.valueOf(rs.getString("statut")),
                        rs.getBoolean("est_verifie"),
                        rs.getTimestamp("date_creation").toLocalDateTime(),
                        rs.getString("nationalite"),
                        rs.getString("photo_de_profil"),
                        rs.getString("bio"),
                        rs.getString("type")
                );
            }

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
        }

        return null;
    }

    // Mettre à jour un admin
    public boolean updateAdmin(Admin admin) {
        String sqlUtilisateur = "UPDATE utilisateur SET nom=?, prenom=?, email=?, mot_de_passe=?, telephone=?, " +
                "role=?, statut=?, est_verifie=?, nationalite=?, photo_de_profil=?, bio=? WHERE id=?";
        String sqlAdmin = "UPDATE admin SET type=? WHERE utilisateur_id=?";

        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);

            // Mettre à jour la table utilisateur
            try (PreparedStatement pstmtUser = conn.prepareStatement(sqlUtilisateur)) {
                pstmtUser.setString(1, admin.getNom());
                pstmtUser.setString(2, admin.getPrenom());
                pstmtUser.setString(3, admin.getEmail());
                pstmtUser.setString(4, admin.getMotDePasse());
                pstmtUser.setInt(5, admin.getTelephone());
                pstmtUser.setString(6, admin.getRole().name());
                pstmtUser.setString(7, admin.getStatut().name());
                pstmtUser.setBoolean(8, admin.isEstVerifie());
                pstmtUser.setString(9, admin.getNationalite());
                pstmtUser.setString(10, admin.getPhotoDeProfil());
                pstmtUser.setString(11, admin.getBio());
                pstmtUser.setInt(12, admin.getId());
                pstmtUser.executeUpdate();
            }

            // Mettre à jour la table admin
            try (PreparedStatement pstmtAdmin = conn.prepareStatement(sqlAdmin)) {
                pstmtAdmin.setString(1, admin.getType());
                pstmtAdmin.setInt(2, admin.getId());
                pstmtAdmin.executeUpdate();
            }

            conn.commit();
            System.out.println("✅ Admin mis à jour");
            return true;

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Supprimer un admin
    public boolean deleteAdmin(int id) {
        String sqlAdmin = "DELETE FROM admin WHERE utilisateur_id = ?";
        String sqlUtilisateur = "DELETE FROM utilisateur WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);

            // Supprimer d'abord de la table admin
            try (PreparedStatement pstmtAdmin = conn.prepareStatement(sqlAdmin)) {
                pstmtAdmin.setInt(1, id);
                pstmtAdmin.executeUpdate();
            }

            // Puis de la table utilisateur
            try (PreparedStatement pstmtUser = conn.prepareStatement(sqlUtilisateur)) {
                pstmtUser.setInt(1, id);
                pstmtUser.executeUpdate();
            }

            conn.commit();
            System.out.println("✅ Admin supprimé");
            return true;

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}