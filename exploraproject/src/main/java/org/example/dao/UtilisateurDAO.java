package org.example.dao;

import org.example.config.DatabaseConnection;
import org.example.entities.Role;
import org.example.entities.Statut;
import org.example.entities.Utilisateur;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class UtilisateurDAO {

    // Ajouter un utilisateur
    public boolean addUtilisateur(Utilisateur utilisateur) {
        String sql = "INSERT INTO utilisateur (nom, prenom, email, mot_de_passe, telephone, role, statut, " +
                "est_verifie, date_creation, nationalite, photo_de_profil, bio) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, utilisateur.getNom());
            pstmt.setString(2, utilisateur.getPrenom());
            pstmt.setString(3, utilisateur.getEmail());
            pstmt.setString(4, utilisateur.getMotDePasse());
            pstmt.setInt(5, utilisateur.getTelephone());
            pstmt.setString(6, utilisateur.getRole().name());
            pstmt.setString(7, utilisateur.getStatut().name());
            pstmt.setBoolean(8, utilisateur.isEstVerifie());
            pstmt.setTimestamp(9, Timestamp.valueOf(utilisateur.getDateCreation()));
            pstmt.setString(10, utilisateur.getNationalite());
            pstmt.setString(11, utilisateur.getPhotoDeProfil());
            pstmt.setString(12, utilisateur.getBio());

            int rows = pstmt.executeUpdate();
            System.out.println("✅ Utilisateur ajouté : " + utilisateur.getNom() + " " + utilisateur.getPrenom());
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de l'ajout : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Récupérer tous les utilisateurs
    public List<Utilisateur> getAllUtilisateurs() {
        List<Utilisateur> utilisateurs = new ArrayList<>();
        String sql = "SELECT * FROM utilisateur";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Utilisateur utilisateur = new Utilisateur(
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
                        rs.getString("bio")
                );
                utilisateurs.add(utilisateur);
            }

            System.out.println("✅ " + utilisateurs.size() + " utilisateurs récupérés");

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de la récupération : " + e.getMessage());
            e.printStackTrace();
        }

        return utilisateurs;
    }

    // Récupérer un utilisateur par ID
    public Utilisateur getUtilisateurById(int id) {
        String sql = "SELECT * FROM utilisateur WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Utilisateur(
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
                        rs.getString("bio")
                );
            }

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
        }

        return null;
    }

    // Récupérer un utilisateur par email
    public Utilisateur getUtilisateurByEmail(String email) {
        String sql = "SELECT * FROM utilisateur WHERE email = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Utilisateur(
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
                        rs.getString("bio")
                );
            }

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
        }

        return null;
    }

    // Mettre à jour un utilisateur
    public boolean updateUtilisateur(Utilisateur utilisateur) {
        String sql = "UPDATE utilisateur SET nom=?, prenom=?, email=?, mot_de_passe=?, telephone=?, " +
                "role=?, statut=?, est_verifie=?, nationalite=?, photo_de_profil=?, bio=? WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, utilisateur.getNom());
            pstmt.setString(2, utilisateur.getPrenom());
            pstmt.setString(3, utilisateur.getEmail());
            pstmt.setString(4, utilisateur.getMotDePasse());
            pstmt.setInt(5, utilisateur.getTelephone());
            pstmt.setString(6, utilisateur.getRole().name());
            pstmt.setString(7, utilisateur.getStatut().name());
            pstmt.setBoolean(8, utilisateur.isEstVerifie());
            pstmt.setString(9, utilisateur.getNationalite());
            pstmt.setString(10, utilisateur.getPhotoDeProfil());
            pstmt.setString(11, utilisateur.getBio());
            pstmt.setInt(12, utilisateur.getId());

            int rows = pstmt.executeUpdate();
            System.out.println("✅ Utilisateur mis à jour");
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Supprimer un utilisateur
    public boolean deleteUtilisateur(int id) {
        String sql = "DELETE FROM utilisateur WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            System.out.println("✅ Utilisateur supprimé");
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Authentification
    public Utilisateur authenticate(String email, String motDePasse) {
        String sql = "SELECT * FROM utilisateur WHERE email = ? AND mot_de_passe = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);
            pstmt.setString(2, motDePasse);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                System.out.println("✅ Authentification réussie pour : " + email);
                return new Utilisateur(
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
                        rs.getString("bio")
                );
            } else {
                System.out.println("❌ Authentification échouée pour : " + email);
            }

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
        }

        return null;
    }
}