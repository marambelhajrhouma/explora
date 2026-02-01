package org.example.dao;

import org.example.config.DatabaseConnection;
import org.example.entities.Badge;
import org.example.entities.Client;
import org.example.entities.Role;
import org.example.entities.Statut;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClientDAO {

    // Ajouter un client
    public boolean addClient(Client client) {
        String sql = "INSERT INTO client (utilisateur_id, pays_residence, ville, adresse, score_fidelite, badge) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection()) {
            // D'abord ajouter l'utilisateur de base
            UtilisateurDAO utilisateurDAO = new UtilisateurDAO();
            if (utilisateurDAO.addUtilisateur(client)) {
                // Récupérer l'ID généré
                String getIdSql = "SELECT id FROM utilisateur WHERE email = ?";
                try (PreparedStatement getIdStmt = conn.prepareStatement(getIdSql)) {
                    getIdStmt.setString(1, client.getEmail());
                    ResultSet rs = getIdStmt.executeQuery();
                    
                    if (rs.next()) {
                        int utilisateurId = rs.getInt("id");
                        client.setId(utilisateurId);
                        
                        // Ajouter les données spécifiques au client
                        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                            pstmt.setInt(1, utilisateurId);
                            pstmt.setString(2, client.getPaysResidence());
                            pstmt.setString(3, client.getVille());
                            pstmt.setString(4, client.getAdresse());
                            pstmt.setInt(5, client.getScoreFidelite());
                            pstmt.setString(6, client.getBadge().name());
                            
                            int rows = pstmt.executeUpdate();
                            System.out.println("✅ Client ajouté : " + client.getNom() + " " + client.getPrenom());
                            return rows > 0;
                        }
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de l'ajout client : " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

    // Récupérer tous les clients
    public List<Client> getAllClients() {
        List<Client> clients = new ArrayList<>();
        String sql = "SELECT u.*, c.pays_residence, c.ville, c.adresse, c.score_fidelite, c.badge " +
                "FROM utilisateur u INNER JOIN client c ON u.id = c.utilisateur_id";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Client client = new Client(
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
                        rs.getString("pays_residence"),
                        rs.getString("ville"),
                        rs.getString("adresse"),
                        rs.getInt("score_fidelite"),
                        Badge.valueOf(rs.getString("badge"))
                );
                clients.add(client);
            }

            System.out.println("✅ " + clients.size() + " clients récupérés");

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de la récupération : " + e.getMessage());
            e.printStackTrace();
        }

        return clients;
    }

    // Récupérer un client par ID
    public Client getClientById(int id) {
        String sql = "SELECT u.*, c.pays_residence, c.ville, c.adresse, c.score_fidelite, c.badge " +
                "FROM utilisateur u INNER JOIN client c ON u.id = c.utilisateur_id WHERE u.id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Client(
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
                        rs.getString("pays_residence"),
                        rs.getString("ville"),
                        rs.getString("adresse"),
                        rs.getInt("score_fidelite"),
                        Badge.valueOf(rs.getString("badge"))
                );
            }

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
        }

        return null;
    }

    // Récupérer clients par badge
    public List<Client> getClientsByBadge(Badge badge) {
        List<Client> clients = new ArrayList<>();
        String sql = "SELECT u.*, c.pays_residence, c.ville, c.adresse, c.score_fidelite, c.badge " +
                "FROM utilisateur u INNER JOIN client c ON u.id = c.utilisateur_id WHERE c.badge = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, badge.name());
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Client client = new Client(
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
                        rs.getString("pays_residence"),
                        rs.getString("ville"),
                        rs.getString("adresse"),
                        rs.getInt("score_fidelite"),
                        Badge.valueOf(rs.getString("badge"))
                );
                clients.add(client);
            }

            System.out.println("✅ " + clients.size() + " clients avec badge " + badge + " récupérés");

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
        }

        return clients;
    }

    // Mettre à jour un client
    public boolean updateClient(Client client) {
        String sqlUtilisateur = "UPDATE utilisateur SET nom=?, prenom=?, email=?, mot_de_passe=?, telephone=?, " +
                "role=?, statut=?, est_verifie=?, nationalite=?, photo_de_profil=?, bio=? WHERE id=?";
        String sqlClient = "UPDATE client SET pays_residence=?, ville=?, adresse=?, score_fidelite=?, badge=? WHERE utilisateur_id=?";

        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);

            // Mettre à jour la table utilisateur
            try (PreparedStatement pstmtUser = conn.prepareStatement(sqlUtilisateur)) {
                pstmtUser.setString(1, client.getNom());
                pstmtUser.setString(2, client.getPrenom());
                pstmtUser.setString(3, client.getEmail());
                pstmtUser.setString(4, client.getMotDePasse());
                pstmtUser.setInt(5, client.getTelephone());
                pstmtUser.setString(6, client.getRole().name());
                pstmtUser.setString(7, client.getStatut().name());
                pstmtUser.setBoolean(8, client.isEstVerifie());
                pstmtUser.setString(9, client.getNationalite());
                pstmtUser.setString(10, client.getPhotoDeProfil());
                pstmtUser.setString(11, client.getBio());
                pstmtUser.setInt(12, client.getId());
                pstmtUser.executeUpdate();
            }

            // Mettre à jour la table client
            try (PreparedStatement pstmtClient = conn.prepareStatement(sqlClient)) {
                pstmtClient.setString(1, client.getPaysResidence());
                pstmtClient.setString(2, client.getVille());
                pstmtClient.setString(3, client.getAdresse());
                pstmtClient.setInt(4, client.getScoreFidelite());
                pstmtClient.setString(5, client.getBadge().name());
                pstmtClient.setInt(6, client.getId());
                pstmtClient.executeUpdate();
            }

            conn.commit();
            System.out.println("✅ Client mis à jour");
            return true;

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Supprimer un client
    public boolean deleteClient(int id) {
        String sqlClient = "DELETE FROM client WHERE utilisateur_id = ?";
        String sqlUtilisateur = "DELETE FROM utilisateur WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);

            // Supprimer d'abord de la table client
            try (PreparedStatement pstmtClient = conn.prepareStatement(sqlClient)) {
                pstmtClient.setInt(1, id);
                pstmtClient.executeUpdate();
            }

            // Puis de la table utilisateur
            try (PreparedStatement pstmtUser = conn.prepareStatement(sqlUtilisateur)) {
                pstmtUser.setInt(1, id);
                pstmtUser.executeUpdate();
            }

            conn.commit();
            System.out.println("✅ Client supprimé");
            return true;

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}