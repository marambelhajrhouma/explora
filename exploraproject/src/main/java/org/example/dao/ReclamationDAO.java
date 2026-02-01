package org.example.dao;

import org.example.config.DatabaseConnection;
import org.example.entities.PrioriteReclamation;
import org.example.entities.Reclamation;
import org.example.entities.StatutReclamation;
import org.example.entities.TypeReclamation;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ReclamationDAO {

    // Ajouter une réclamation
    public boolean addReclamation(Reclamation reclamation) {
        String sql = "INSERT INTO reclamation (date_creation, date_cloture, statut, priorite, type, description, client_id) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setTimestamp(1, Timestamp.valueOf(reclamation.getDateCreation()));
            pstmt.setTimestamp(2, reclamation.getDateCloture() != null ? 
                    Timestamp.valueOf(reclamation.getDateCloture()) : null);
            pstmt.setString(3, reclamation.getStatut().name());
            pstmt.setString(4, reclamation.getPriorite().name());
            pstmt.setString(5, reclamation.getType().name());
            pstmt.setString(6, reclamation.getDescription());
            pstmt.setInt(7, reclamation.getClientId());

            int rows = pstmt.executeUpdate();
            System.out.println("✅ Réclamation ajoutée : " + reclamation.getType() + " pour client ID: " + reclamation.getClientId());
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de l'ajout : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Récupérer toutes les réclamations
    public List<Reclamation> getAllReclamations() {
        List<Reclamation> reclamations = new ArrayList<>();
        String sql = "SELECT * FROM reclamation";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Reclamation reclamation = new Reclamation(
                        rs.getInt("id"),
                        rs.getTimestamp("date_creation").toLocalDateTime(),
                        rs.getTimestamp("date_cloture") != null ? 
                                rs.getTimestamp("date_cloture").toLocalDateTime() : null,
                        StatutReclamation.valueOf(rs.getString("statut")),
                        PrioriteReclamation.valueOf(rs.getString("priorite")),
                        TypeReclamation.valueOf(rs.getString("type")),
                        rs.getString("description"),
                        rs.getInt("client_id")
                );
                reclamations.add(reclamation);
            }

            System.out.println("✅ " + reclamations.size() + " réclamations récupérées");

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de la récupération : " + e.getMessage());
            e.printStackTrace();
        }

        return reclamations;
    }

    // Récupérer une réclamation par ID
    public Reclamation getReclamationById(int id) {
        String sql = "SELECT * FROM reclamation WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Reclamation(
                        rs.getInt("id"),
                        rs.getTimestamp("date_creation").toLocalDateTime(),
                        rs.getTimestamp("date_cloture") != null ? 
                                rs.getTimestamp("date_cloture").toLocalDateTime() : null,
                        StatutReclamation.valueOf(rs.getString("statut")),
                        PrioriteReclamation.valueOf(rs.getString("priorite")),
                        TypeReclamation.valueOf(rs.getString("type")),
                        rs.getString("description"),
                        rs.getInt("client_id")
                );
            }

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
        }

        return null;
    }

    // Récupérer les réclamations d'un client spécifique
    public List<Reclamation> getReclamationsByClientId(int clientId) {
        List<Reclamation> reclamations = new ArrayList<>();
        String sql = "SELECT * FROM reclamation WHERE client_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, clientId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Reclamation reclamation = new Reclamation(
                        rs.getInt("id"),
                        rs.getTimestamp("date_creation").toLocalDateTime(),
                        rs.getTimestamp("date_cloture") != null ? 
                                rs.getTimestamp("date_cloture").toLocalDateTime() : null,
                        StatutReclamation.valueOf(rs.getString("statut")),
                        PrioriteReclamation.valueOf(rs.getString("priorite")),
                        TypeReclamation.valueOf(rs.getString("type")),
                        rs.getString("description"),
                        rs.getInt("client_id")
                );
                reclamations.add(reclamation);
            }

            System.out.println("✅ " + reclamations.size() + " réclamations pour client ID: " + clientId + " récupérées");

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
        }

        return reclamations;
    }

    // Récupérer les réclamations ouvertes d'un client
    public List<Reclamation> getReclamationsOuvertesByClientId(int clientId) {
        List<Reclamation> reclamations = new ArrayList<>();
        String sql = "SELECT * FROM reclamation WHERE client_id = ? AND statut IN ('OUVERTE', 'EN_COURS')";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, clientId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Reclamation reclamation = new Reclamation(
                        rs.getInt("id"),
                        rs.getTimestamp("date_creation").toLocalDateTime(),
                        rs.getTimestamp("date_cloture") != null ? 
                                rs.getTimestamp("date_cloture").toLocalDateTime() : null,
                        StatutReclamation.valueOf(rs.getString("statut")),
                        PrioriteReclamation.valueOf(rs.getString("priorite")),
                        TypeReclamation.valueOf(rs.getString("type")),
                        rs.getString("description"),
                        rs.getInt("client_id")
                );
                reclamations.add(reclamation);
            }

            System.out.println("✅ " + reclamations.size() + " réclamations ouvertes pour client ID: " + clientId + " récupérées");

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
        }

        return reclamations;
    }

    // Récupérer les réclamations par statut
    public List<Reclamation> getReclamationsByStatut(StatutReclamation statut) {
        List<Reclamation> reclamations = new ArrayList<>();
        String sql = "SELECT * FROM reclamation WHERE statut = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, statut.name());
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Reclamation reclamation = new Reclamation(
                        rs.getInt("id"),
                        rs.getTimestamp("date_creation").toLocalDateTime(),
                        rs.getTimestamp("date_cloture") != null ? 
                                rs.getTimestamp("date_cloture").toLocalDateTime() : null,
                        StatutReclamation.valueOf(rs.getString("statut")),
                        PrioriteReclamation.valueOf(rs.getString("priorite")),
                        TypeReclamation.valueOf(rs.getString("type")),
                        rs.getString("description"),
                        rs.getInt("client_id")
                );
                reclamations.add(reclamation);
            }

            System.out.println("✅ " + reclamations.size() + " réclamations avec statut " + statut + " récupérées");

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
        }

        return reclamations;
    }

    // Récupérer les réclamations par priorité
    public List<Reclamation> getReclamationsByPriorite(PrioriteReclamation priorite) {
        List<Reclamation> reclamations = new ArrayList<>();
        String sql = "SELECT * FROM reclamation WHERE priorite = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, priorite.name());
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Reclamation reclamation = new Reclamation(
                        rs.getInt("id"),
                        rs.getTimestamp("date_creation").toLocalDateTime(),
                        rs.getTimestamp("date_cloture") != null ? 
                                rs.getTimestamp("date_cloture").toLocalDateTime() : null,
                        StatutReclamation.valueOf(rs.getString("statut")),
                        PrioriteReclamation.valueOf(rs.getString("priorite")),
                        TypeReclamation.valueOf(rs.getString("type")),
                        rs.getString("description"),
                        rs.getInt("client_id")
                );
                reclamations.add(reclamation);
            }

            System.out.println("✅ " + reclamations.size() + " réclamations avec priorité " + priorite + " récupérées");

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
        }

        return reclamations;
    }

    // Mettre à jour une réclamation
    public boolean updateReclamation(Reclamation reclamation) {
        String sql = "UPDATE reclamation SET date_cloture=?, statut=?, priorite=?, type=?, description=?, client_id=? WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setTimestamp(1, reclamation.getDateCloture() != null ? 
                    Timestamp.valueOf(reclamation.getDateCloture()) : null);
            pstmt.setString(2, reclamation.getStatut().name());
            pstmt.setString(3, reclamation.getPriorite().name());
            pstmt.setString(4, reclamation.getType().name());
            pstmt.setString(5, reclamation.getDescription());
            pstmt.setInt(6, reclamation.getClientId());
            pstmt.setInt(7, reclamation.getId());

            int rows = pstmt.executeUpdate();
            System.out.println("✅ Réclamation mise à jour");
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Changer le statut d'une réclamation
    public boolean changerStatut(int id, StatutReclamation nouveauStatut) {
        String sql = "UPDATE reclamation SET statut=?, date_cloture=? WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, nouveauStatut.name());
            
            // Si le statut indique une fermeture, mettre la date de clôture
            if (nouveauStatut == StatutReclamation.FERMEE || 
                nouveauStatut == StatutReclamation.RESOLUE || 
                nouveauStatut == StatutReclamation.REJETEE) {
                pstmt.setTimestamp(2, Timestamp.valueOf(LocalDateTime.now()));
            } else {
                pstmt.setTimestamp(2, null);
            }
            
            pstmt.setInt(3, id);

            int rows = pstmt.executeUpdate();
            System.out.println("✅ Statut de la réclamation #" + id + " changé vers " + nouveauStatut);
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Supprimer une réclamation
    public boolean deleteReclamation(int id) {
        String sql = "DELETE FROM reclamation WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            System.out.println("✅ Réclamation supprimée");
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}