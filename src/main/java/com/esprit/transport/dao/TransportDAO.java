package com.esprit.transport.dao;

import com.esprit.transport.model.Transport;
import com.esprit.transport.util.DBConnection;

import java.sql.*;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class TransportDAO {

    private Connection conn = DBConnection.getConnection();

    // Récupérer tous les transports
    public List<Transport> getAll() {
        List<Transport> list = new ArrayList<>();
        String sql = "SELECT * FROM transport";

        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapResultSetToTransport(rs));
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération des transports");
            e.printStackTrace();
        }
        return list;
    }

    // Récupérer un transport par ID
    public Transport getById(int id) {
        String sql = "SELECT * FROM transport WHERE id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapResultSetToTransport(rs);
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération du transport #" + id);
            e.printStackTrace();
        }
        return null;
    }

    // Ajouter un transport
    public void add(Transport t) {
        String sql = "INSERT INTO transport(type, categorie, origine, destination, " +
                "date_depart, date_arrivee, heure_depart, heure_arrivee, " +
                "prix, places_disponibles, compagnie, numero_vol) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, t.getType());
            ps.setString(2, t.getCategorie());
            ps.setString(3, t.getOrigine());
            ps.setString(4, t.getDestination());
            ps.setDate(5, Date.valueOf(t.getDateDepart()));
            ps.setDate(6, t.getDateArrivee() != null ? Date.valueOf(t.getDateArrivee()) : null);
            ps.setTime(7, t.getHeureDepart() != null ? Time.valueOf(t.getHeureDepart()) : null);
            ps.setTime(8, t.getHeureArrivee() != null ? Time.valueOf(t.getHeureArrivee()) : null);
            ps.setDouble(9, t.getPrix());
            ps.setInt(10, t.getPlacesDisponibles());
            ps.setString(11, t.getCompagnie());
            ps.setString(12, t.getNumeroVol());

            ps.executeUpdate();
            System.out.println("✓ Transport ajouté avec succès");
        } catch (SQLException e) {
            System.err.println("Erreur lors de l'ajout du transport");
            e.printStackTrace();
        }
    }

    // Mettre à jour un transport
    public void update(Transport t) {
        String sql = "UPDATE transport SET type=?, categorie=?, origine=?, destination=?, " +
                "date_depart=?, date_arrivee=?, heure_depart=?, heure_arrivee=?, " +
                "prix=?, places_disponibles=?, compagnie=?, numero_vol=? WHERE id=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, t.getType());
            ps.setString(2, t.getCategorie());
            ps.setString(3, t.getOrigine());
            ps.setString(4, t.getDestination());
            ps.setDate(5, Date.valueOf(t.getDateDepart()));
            ps.setDate(6, t.getDateArrivee() != null ? Date.valueOf(t.getDateArrivee()) : null);
            ps.setTime(7, t.getHeureDepart() != null ? Time.valueOf(t.getHeureDepart()) : null);
            ps.setTime(8, t.getHeureArrivee() != null ? Time.valueOf(t.getHeureArrivee()) : null);
            ps.setDouble(9, t.getPrix());
            ps.setInt(10, t.getPlacesDisponibles());
            ps.setString(11, t.getCompagnie());
            ps.setString(12, t.getNumeroVol());
            ps.setInt(13, t.getId());

            ps.executeUpdate();
            System.out.println("✓ Transport mis à jour avec succès");
        } catch (SQLException e) {
            System.err.println("Erreur lors de la mise à jour du transport");
            e.printStackTrace();
        }
    }

    // Supprimer un transport
    public void delete(int id) {
        String sql = "DELETE FROM transport WHERE id=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("✓ Transport supprimé avec succès");
        } catch (SQLException e) {
            System.err.println("Erreur lors de la suppression du transport");
            e.printStackTrace();
        }
    }

    // NOUVELLES MÉTHODES UTILES

    // Rechercher des transports par origine et destination
    public List<Transport> rechercherTransports(String origine, String destination) {
        List<Transport> list = new ArrayList<>();
        String sql = "SELECT * FROM transport WHERE origine = ? AND destination = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, origine);
            ps.setString(2, destination);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapResultSetToTransport(rs));
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la recherche de transports");
            e.printStackTrace();
        }
        return list;
    }

    // Récupérer les transports par catégorie (PRE_VOYAGE ou EN_COURS)
    public List<Transport> getByCategorie(String categorie) {
        List<Transport> list = new ArrayList<>();
        String sql = "SELECT * FROM transport WHERE categorie = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, categorie);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapResultSetToTransport(rs));
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération par catégorie");
            e.printStackTrace();
        }
        return list;
    }

    // Récupérer les transports disponibles (avec places > 0)
    public List<Transport> getTransportsDisponibles() {
        List<Transport> list = new ArrayList<>();
        String sql = "SELECT * FROM transport WHERE places_disponibles > 0";

        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapResultSetToTransport(rs));
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération des transports disponibles");
            e.printStackTrace();
        }
        return list;
    }

    // Vérifier si un transport a assez de places disponibles
    public boolean verifierDisponibilite(int transportId, int nombrePlaces) {
        String sql = "SELECT places_disponibles FROM transport WHERE id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, transportId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int placesDisponibles = rs.getInt("places_disponibles");
                return placesDisponibles >= nombrePlaces;
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la vérification de disponibilité");
            e.printStackTrace();
        }
        return false;
    }

    // Décrémenter les places disponibles après réservation
    public boolean diminuerPlaces(int transportId, int nombrePlaces) {
        String sql = "UPDATE transport SET places_disponibles = places_disponibles - ? WHERE id = ? AND places_disponibles >= ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, nombrePlaces);
            ps.setInt(2, transportId);
            ps.setInt(3, nombrePlaces);

            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("✓ Places mises à jour");
                return true;
            } else {
                System.err.println("⚠ Pas assez de places disponibles");
                return false;
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la mise à jour des places");
            e.printStackTrace();
            return false;
        }
    }

    // Augmenter les places disponibles (en cas d'annulation)
    public void augmenterPlaces(int transportId, int nombrePlaces) {
        String sql = "UPDATE transport SET places_disponibles = places_disponibles + ? WHERE id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, nombrePlaces);
            ps.setInt(2, transportId);
            ps.executeUpdate();
            System.out.println("✓ Places restituées");
        } catch (SQLException e) {
            System.err.println("Erreur lors de la restitution des places");
            e.printStackTrace();
        }
    }

    // Méthode utilitaire pour mapper ResultSet vers Transport
    private Transport mapResultSetToTransport(ResultSet rs) throws SQLException {
        Transport t = new Transport();
        t.setId(rs.getInt("id"));
        t.setType(rs.getString("type"));
        t.setCategorie(rs.getString("categorie"));
        t.setOrigine(rs.getString("origine"));
        t.setDestination(rs.getString("destination"));
        t.setDateDepart(rs.getDate("date_depart").toLocalDate());

        // Gérer les champs nullable
        Date dateArrivee = rs.getDate("date_arrivee");
        t.setDateArrivee(dateArrivee != null ? dateArrivee.toLocalDate() : null);

        Time heureDepart = rs.getTime("heure_depart");
        t.setHeureDepart(heureDepart != null ? heureDepart.toLocalTime() : null);

        Time heureArrivee = rs.getTime("heure_arrivee");
        t.setHeureArrivee(heureArrivee != null ? heureArrivee.toLocalTime() : null);

        t.setPrix(rs.getDouble("prix"));
        t.setPlacesDisponibles(rs.getInt("places_disponibles"));
        t.setCompagnie(rs.getString("compagnie"));
        t.setNumeroVol(rs.getString("numero_vol"));

        return t;
    }
}