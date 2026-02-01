package org.example.dao;

import org.example.config.DatabaseConnection;
import org.example.entities.Agent;
import org.example.entities.Domaine;
import org.example.entities.Role;
import org.example.entities.Statut;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AgentDAO {

    // Ajouter un agent
    public boolean addAgent(Agent agent) {
        String sql = "INSERT INTO agent (utilisateur_id, matricule, agence, domaine, telephone_entreprise, " +
                "email_professionnel, adresse, pays, statut) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection()) {
            // D'abord ajouter l'utilisateur de base
            UtilisateurDAO utilisateurDAO = new UtilisateurDAO();
            if (utilisateurDAO.addUtilisateur(agent)) {
                // Récupérer l'ID généré
                String getIdSql = "SELECT id FROM utilisateur WHERE email = ?";
                try (PreparedStatement getIdStmt = conn.prepareStatement(getIdSql)) {
                    getIdStmt.setString(1, agent.getEmail());
                    ResultSet rs = getIdStmt.executeQuery();
                    
                    if (rs.next()) {
                        int utilisateurId = rs.getInt("id");
                        agent.setId(utilisateurId);
                        
                        // Ajouter les données spécifiques à l'agent
                        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                            pstmt.setInt(1, utilisateurId);
                            pstmt.setInt(2, agent.getMatricule());
                            pstmt.setString(3, agent.getAgence());
                            pstmt.setString(4, agent.getDomaine().name());
                            pstmt.setInt(5, agent.getTelephoneEntreprise());
                            pstmt.setString(6, agent.getEmailProfessionnel());
                            pstmt.setString(7, agent.getAdresse());
                            pstmt.setString(8, agent.getPays());
                            pstmt.setString(9, agent.getStatut().name());
                            
                            int rows = pstmt.executeUpdate();
                            System.out.println("✅ Agent ajouté : " + agent.getNom() + " " + agent.getPrenom() + " (matricule: " + agent.getMatricule() + ")");
                            return rows > 0;
                        }
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de l'ajout agent : " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

    // Récupérer tous les agents
    public List<Agent> getAllAgents() {
        List<Agent> agents = new ArrayList<>();
        String sql = "SELECT u.*, a.matricule, a.agence, a.domaine, a.telephone_entreprise, " +
                "a.email_professionnel, a.adresse, a.pays, a.statut as agent_statut " +
                "FROM utilisateur u INNER JOIN agent a ON u.id = a.utilisateur_id";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Agent agent = new Agent(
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
                        rs.getInt("matricule"),
                        rs.getString("agence"),
                        Domaine.valueOf(rs.getString("domaine")),
                        rs.getInt("telephone_entreprise"),
                        rs.getString("email_professionnel"),
                        rs.getString("adresse"),
                        rs.getString("pays"),
                        Statut.valueOf(rs.getString("agent_statut"))
                );
                agents.add(agent);
            }

            System.out.println("✅ " + agents.size() + " agents récupérés");

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de la récupération : " + e.getMessage());
            e.printStackTrace();
        }

        return agents;
    }

    // Récupérer un agent par ID
    public Agent getAgentById(int id) {
        String sql = "SELECT u.*, a.matricule, a.agence, a.domaine, a.telephone_entreprise, " +
                "a.email_professionnel, a.adresse, a.pays, a.statut as agent_statut " +
                "FROM utilisateur u INNER JOIN agent a ON u.id = a.utilisateur_id WHERE u.id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Agent(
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
                        rs.getInt("matricule"),
                        rs.getString("agence"),
                        Domaine.valueOf(rs.getString("domaine")),
                        rs.getInt("telephone_entreprise"),
                        rs.getString("email_professionnel"),
                        rs.getString("adresse"),
                        rs.getString("pays"),
                        Statut.valueOf(rs.getString("agent_statut"))
                );
            }

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
        }

        return null;
    }

    // Récupérer agents par domaine
    public List<Agent> getAgentsByDomaine(Domaine domaine) {
        List<Agent> agents = new ArrayList<>();
        String sql = "SELECT u.*, a.matricule, a.agence, a.domaine, a.telephone_entreprise, " +
                "a.email_professionnel, a.adresse, a.pays, a.statut as agent_statut " +
                "FROM utilisateur u INNER JOIN agent a ON u.id = a.utilisateur_id WHERE a.domaine = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, domaine.name());
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Agent agent = new Agent(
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
                        rs.getInt("matricule"),
                        rs.getString("agence"),
                        Domaine.valueOf(rs.getString("domaine")),
                        rs.getInt("telephone_entreprise"),
                        rs.getString("email_professionnel"),
                        rs.getString("adresse"),
                        rs.getString("pays"),
                        Statut.valueOf(rs.getString("agent_statut"))
                );
                agents.add(agent);
            }

            System.out.println("✅ " + agents.size() + " agents du domaine " + domaine + " récupérés");

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
        }

        return agents;
    }

    // Récupérer agent par matricule
    public Agent getAgentByMatricule(int matricule) {
        String sql = "SELECT u.*, a.matricule, a.agence, a.domaine, a.telephone_entreprise, " +
                "a.email_professionnel, a.adresse, a.pays, a.statut as agent_statut " +
                "FROM utilisateur u INNER JOIN agent a ON u.id = a.utilisateur_id WHERE a.matricule = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, matricule);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Agent(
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
                        rs.getInt("matricule"),
                        rs.getString("agence"),
                        Domaine.valueOf(rs.getString("domaine")),
                        rs.getInt("telephone_entreprise"),
                        rs.getString("email_professionnel"),
                        rs.getString("adresse"),
                        rs.getString("pays"),
                        Statut.valueOf(rs.getString("agent_statut"))
                );
            }

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
        }

        return null;
    }

    // Mettre à jour un agent
    public boolean updateAgent(Agent agent) {
        String sqlUtilisateur = "UPDATE utilisateur SET nom=?, prenom=?, email=?, mot_de_passe=?, telephone=?, " +
                "role=?, statut=?, est_verifie=?, nationalite=?, photo_de_profil=?, bio=? WHERE id=?";
        String sqlAgent = "UPDATE agent SET matricule=?, agence=?, domaine=?, telephone_entreprise=?, " +
                "email_professionnel=?, adresse=?, pays=?, statut=? WHERE utilisateur_id=?";

        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);

            // Mettre à jour la table utilisateur
            try (PreparedStatement pstmtUser = conn.prepareStatement(sqlUtilisateur)) {
                pstmtUser.setString(1, agent.getNom());
                pstmtUser.setString(2, agent.getPrenom());
                pstmtUser.setString(3, agent.getEmail());
                pstmtUser.setString(4, agent.getMotDePasse());
                pstmtUser.setInt(5, agent.getTelephone());
                pstmtUser.setString(6, agent.getRole().name());
                pstmtUser.setString(7, agent.getStatut().name());
                pstmtUser.setBoolean(8, agent.isEstVerifie());
                pstmtUser.setString(9, agent.getNationalite());
                pstmtUser.setString(10, agent.getPhotoDeProfil());
                pstmtUser.setString(11, agent.getBio());
                pstmtUser.setInt(12, agent.getId());
                pstmtUser.executeUpdate();
            }

            // Mettre à jour la table agent
            try (PreparedStatement pstmtAgent = conn.prepareStatement(sqlAgent)) {
                pstmtAgent.setInt(1, agent.getMatricule());
                pstmtAgent.setString(2, agent.getAgence());
                pstmtAgent.setString(3, agent.getDomaine().name());
                pstmtAgent.setInt(4, agent.getTelephoneEntreprise());
                pstmtAgent.setString(5, agent.getEmailProfessionnel());
                pstmtAgent.setString(6, agent.getAdresse());
                pstmtAgent.setString(7, agent.getPays());
                pstmtAgent.setString(8, agent.getStatut().name());
                pstmtAgent.setInt(9, agent.getId());
                pstmtAgent.executeUpdate();
            }

            conn.commit();
            System.out.println("✅ Agent mis à jour");
            return true;

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Supprimer un agent
    public boolean deleteAgent(int id) {
        String sqlAgent = "DELETE FROM agent WHERE utilisateur_id = ?";
        String sqlUtilisateur = "DELETE FROM utilisateur WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);

            // Supprimer d'abord de la table agent
            try (PreparedStatement pstmtAgent = conn.prepareStatement(sqlAgent)) {
                pstmtAgent.setInt(1, id);
                pstmtAgent.executeUpdate();
            }

            // Puis de la table utilisateur
            try (PreparedStatement pstmtUser = conn.prepareStatement(sqlUtilisateur)) {
                pstmtUser.setInt(1, id);
                pstmtUser.executeUpdate();
            }

            conn.commit();
            System.out.println("✅ Agent supprimé");
            return true;

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}