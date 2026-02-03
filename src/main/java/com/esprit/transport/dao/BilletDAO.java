package com.esprit.transport.dao;

import com.esprit.transport.model.Billet;
import com.esprit.transport.util.DBConnection;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BilletDAO {

    private Connection conn = DBConnection.getConnection();

    // Récupérer tous les billets
    public List<Billet> getAll() {
        List<Billet> list = new ArrayList<>();
        String sql = "SELECT * FROM billet";

        Statement st = null;
        ResultSet rs = null;

        try {
            st = conn.createStatement();
            rs = st.executeQuery(sql);

            while (rs.next()) {
                list.add(mapResultSetToBillet(rs));
            }
            System.out.println("✓ " + list.size() + " billet(s) récupéré(s)");
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération des billets");
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (st != null) st.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return list;
    }

    // Récupérer un billet par ID
    public Billet getById(int id) {
        String sql = "SELECT * FROM billet WHERE id = ?";
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();

            if (rs.next()) {
                return mapResultSetToBillet(rs);
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération du billet #" + id);
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    // Ajouter un billet - ✅ CORRECTION ICI
    public void add(Billet b) {
        String sql = "INSERT INTO billet(transport_id, user_id, voyage_id, nombre_places, " +
                "prix_total, date_reservation, statut) VALUES (?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement ps = null;

        try {
            ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, b.getTransportId());
            ps.setInt(2, b.getUserId());          // ✅ CORRIGÉ : était en double
            ps.setInt(3, b.getVoyageId());         // ✅ CORRIGÉ : c'était voyage_id
            ps.setInt(4, b.getNombrePlaces());
            ps.setDouble(5, b.getPrixTotal());
            ps.setDate(6, Date.valueOf(b.getDateReservation()));
            ps.setString(7, b.getStatut() != null ? b.getStatut() : "EN_ATTENTE");

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                // Récupérer l'ID généré
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    b.setId(rs.getInt(1));
                }
                rs.close();
            }

            System.out.println("✓ Billet ajouté avec succès (ID: " + b.getId() + ")");

        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de l'ajout du billet");
            e.printStackTrace();
        } finally {
            try {
                if (ps != null) ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    // Mettre à jour un billet
    public void update(Billet b) {
        String sql = "UPDATE billet SET transport_id=?, user_id=?, voyage_id=?, nombre_places=?, " +
                "prix_total=?, date_reservation=?, statut=? WHERE id=?";

        PreparedStatement ps = null;

        try {
            ps = conn.prepareStatement(sql);
            ps.setInt(1, b.getTransportId());
            ps.setInt(2, b.getUserId());
            ps.setInt(3, b.getVoyageId());
            ps.setInt(4, b.getNombrePlaces());
            ps.setDouble(5, b.getPrixTotal());
            ps.setDate(6, Date.valueOf(b.getDateReservation()));
            ps.setString(7, b.getStatut());
            ps.setInt(8, b.getId());

            ps.executeUpdate();
            System.out.println("✓ Billet mis à jour avec succès");
        } catch (SQLException e) {
            System.err.println("Erreur lors de la mise à jour du billet");
            e.printStackTrace();
        } finally {
            try {
                if (ps != null) ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    // Supprimer un billet
    public void delete(int id) {
        String sql = "DELETE FROM billet WHERE id=?";
        PreparedStatement ps = null;

        try {
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("✓ Billet supprimé avec succès");
        } catch (SQLException e) {
            System.err.println("Erreur lors de la suppression du billet");
            e.printStackTrace();
        } finally {
            try {
                if (ps != null) ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    // Récupérer les billets d'un utilisateur
    public List<Billet> getByUserId(int userId) {
        List<Billet> list = new ArrayList<>();
        String sql = "SELECT * FROM billet WHERE user_id = ?";
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);
            rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapResultSetToBillet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération des billets de l'utilisateur");
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return list;
    }

    // Récupérer les billets d'un voyage
    public List<Billet> getByVoyageId(int voyageId) {
        List<Billet> list = new ArrayList<>();
        String sql = "SELECT * FROM billet WHERE voyage_id = ?";
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            ps = conn.prepareStatement(sql);
            ps.setInt(1, voyageId);
            rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapResultSetToBillet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération des billets du voyage");
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return list;
    }

    // Récupérer les billets par statut
    public List<Billet> getByStatut(String statut) {
        List<Billet> list = new ArrayList<>();
        String sql = "SELECT * FROM billet WHERE statut = ?";
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            ps = conn.prepareStatement(sql);
            ps.setString(1, statut);
            rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapResultSetToBillet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération des billets par statut");
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return list;
    }

    // Changer le statut d'un billet
    public void changerStatut(int billetId, String nouveauStatut) {
        String sql = "UPDATE billet SET statut = ? WHERE id = ?";
        PreparedStatement ps = null;

        try {
            ps = conn.prepareStatement(sql);
            ps.setString(1, nouveauStatut);
            ps.setInt(2, billetId);
            ps.executeUpdate();
            System.out.println("✓ Statut du billet changé en: " + nouveauStatut);
        } catch (SQLException e) {
            System.err.println("Erreur lors du changement de statut");
            e.printStackTrace();
        } finally {
            try {
                if (ps != null) ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    // Calculer le prix total des billets d'un voyage
    public double calculerPrixTotalVoyage(int voyageId) {
        String sql = "SELECT SUM(prix_total) as total FROM billet WHERE voyage_id = ? AND statut != 'ANNULE'";
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            ps = conn.prepareStatement(sql);
            ps.setInt(1, voyageId);
            rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("total");
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors du calcul du prix total");
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return 0.0;
    }

    // Compter le nombre de billets d'un transport
    public int compterBilletsParTransport(int transportId) {
        String sql = "SELECT COUNT(*) as total FROM billet WHERE transport_id = ? AND statut != 'ANNULE'";
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            ps = conn.prepareStatement(sql);
            ps.setInt(1, transportId);
            rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors du comptage des billets");
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return 0;
    }

    // Méthode utilitaire pour mapper ResultSet vers Billet
    private Billet mapResultSetToBillet(ResultSet rs) throws SQLException {
        Billet b = new Billet();
        b.setId(rs.getInt("id"));
        b.setTransportId(rs.getInt("transport_id"));
        b.setUserId(rs.getInt("user_id"));
        b.setVoyageId(rs.getInt("voyage_id"));
        b.setNombrePlaces(rs.getInt("nombre_places"));
        b.setPrixTotal(rs.getDouble("prix_total"));

        Date dateReservation = rs.getDate("date_reservation");
        if (dateReservation != null) {
            b.setDateReservation(dateReservation.toLocalDate());
        }

        b.setStatut(rs.getString("statut"));
        return b;
    }

}