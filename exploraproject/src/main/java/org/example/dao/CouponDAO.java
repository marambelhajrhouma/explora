package org.example.dao;

import org.example.config.DatabaseConnection;
import org.example.entities.Coupon;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CouponDAO {

    // Ajouter un coupon
    public boolean addCoupon(Coupon coupon) {
        String sql = "INSERT INTO coupon (type, code, date_creation, date_expiration, actif, " +
                "montant_minimum, valeur_reduction, pourcentage, client_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, coupon.getType());
            pstmt.setString(2, coupon.getCode());
            pstmt.setTimestamp(3, Timestamp.valueOf(coupon.getDateCreation()));
            pstmt.setDate(4, Date.valueOf(coupon.getDateExpiration()));
            pstmt.setBoolean(5, coupon.isActif());
            pstmt.setDouble(6, coupon.getMontantMinimum());
            pstmt.setDouble(7, coupon.getValeurReduction());
            pstmt.setDouble(8, coupon.getPourcentage());
            pstmt.setInt(9, coupon.getClientId());

            int rows = pstmt.executeUpdate();
            System.out.println("✅ Coupon ajouté : " + coupon.getCode() + " pour client ID: " + coupon.getClientId());
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de l'ajout : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Récupérer tous les coupons
    public List<Coupon> getAllCoupons() {
        List<Coupon> coupons = new ArrayList<>();
        String sql = "SELECT * FROM coupon";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Coupon coupon = new Coupon(
                        rs.getInt("id"),
                        rs.getString("type"),
                        rs.getString("code"),
                        rs.getTimestamp("date_creation").toLocalDateTime(),
                        rs.getDate("date_expiration").toLocalDate(),
                        rs.getBoolean("actif"),
                        rs.getDouble("montant_minimum"),
                        rs.getDouble("valeur_reduction"),
                        rs.getDouble("pourcentage"),
                        rs.getInt("client_id")
                );
                coupons.add(coupon);
            }

            System.out.println("✅ " + coupons.size() + " coupons récupérés");

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de la récupération : " + e.getMessage());
            e.printStackTrace();
        }

        return coupons;
    }

    // Récupérer un coupon par ID
    public Coupon getCouponById(int id) {
        String sql = "SELECT * FROM coupon WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Coupon(
                        rs.getInt("id"),
                        rs.getString("type"),
                        rs.getString("code"),
                        rs.getTimestamp("date_creation").toLocalDateTime(),
                        rs.getDate("date_expiration").toLocalDate(),
                        rs.getBoolean("actif"),
                        rs.getDouble("montant_minimum"),
                        rs.getDouble("valeur_reduction"),
                        rs.getDouble("pourcentage"),
                        rs.getInt("client_id")
                );
            }

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
        }

        return null;
    }

    // Récupérer un coupon par code
    public Coupon getCouponByCode(String code) {
        String sql = "SELECT * FROM coupon WHERE code = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, code);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Coupon(
                        rs.getInt("id"),
                        rs.getString("type"),
                        rs.getString("code"),
                        rs.getTimestamp("date_creation").toLocalDateTime(),
                        rs.getDate("date_expiration").toLocalDate(),
                        rs.getBoolean("actif"),
                        rs.getDouble("montant_minimum"),
                        rs.getDouble("valeur_reduction"),
                        rs.getDouble("pourcentage"),
                        rs.getInt("client_id")
                );
            }

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
        }

        return null;
    }

    // Récupérer les coupons d'un client spécifique
    public List<Coupon> getCouponsByClientId(int clientId) {
        List<Coupon> coupons = new ArrayList<>();
        String sql = "SELECT * FROM coupon WHERE client_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, clientId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Coupon coupon = new Coupon(
                        rs.getInt("id"),
                        rs.getString("type"),
                        rs.getString("code"),
                        rs.getTimestamp("date_creation").toLocalDateTime(),
                        rs.getDate("date_expiration").toLocalDate(),
                        rs.getBoolean("actif"),
                        rs.getDouble("montant_minimum"),
                        rs.getDouble("valeur_reduction"),
                        rs.getDouble("pourcentage"),
                        rs.getInt("client_id")
                );
                coupons.add(coupon);
            }

            System.out.println("✅ " + coupons.size() + " coupons pour client ID: " + clientId + " récupérés");

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de la récupération : " + e.getMessage());
            e.printStackTrace();
        }

        return coupons;
    }

    // Récupérer les coupons actifs d'un client
    public List<Coupon> getCouponsActifsByClientId(int clientId) {
        List<Coupon> coupons = new ArrayList<>();
        String sql = "SELECT * FROM coupon WHERE client_id = ? AND actif = true AND date_expiration > CURRENT_DATE";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, clientId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Coupon coupon = new Coupon(
                        rs.getInt("id"),
                        rs.getString("type"),
                        rs.getString("code"),
                        rs.getTimestamp("date_creation").toLocalDateTime(),
                        rs.getDate("date_expiration").toLocalDate(),
                        rs.getBoolean("actif"),
                        rs.getDouble("montant_minimum"),
                        rs.getDouble("valeur_reduction"),
                        rs.getDouble("pourcentage"),
                        rs.getInt("client_id")
                );
                coupons.add(coupon);
            }

            System.out.println("✅ " + coupons.size() + " coupons actifs pour client ID: " + clientId + " récupérés");

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de la récupération : " + e.getMessage());
            e.printStackTrace();
        }

        return coupons;
    }

    // Récupérer les coupons actifs
    public List<Coupon> getCouponsActifs() {
        List<Coupon> coupons = new ArrayList<>();
        String sql = "SELECT * FROM coupon WHERE actif = true AND date_expiration > CURRENT_DATE";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Coupon coupon = new Coupon(
                        rs.getInt("id"),
                        rs.getString("type"),
                        rs.getString("code"),
                        rs.getTimestamp("date_creation").toLocalDateTime(),
                        rs.getDate("date_expiration").toLocalDate(),
                        rs.getBoolean("actif"),
                        rs.getDouble("montant_minimum"),
                        rs.getDouble("valeur_reduction"),
                        rs.getDouble("pourcentage"),
                        rs.getInt("client_id")
                );
                coupons.add(coupon);
            }

            System.out.println("✅ " + coupons.size() + " coupons actifs récupérés");

        } catch (SQLException e) {
            System.out.println("❌ Erreur lors de la récupération : " + e.getMessage());
            e.printStackTrace();
        }

        return coupons;
    }

    // Mettre à jour un coupon
    public boolean updateCoupon(Coupon coupon) {
        String sql = "UPDATE coupon SET type=?, code=?, date_expiration=?, actif=?, " +
                "montant_minimum=?, valeur_reduction=?, pourcentage=?, client_id=? WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, coupon.getType());
            pstmt.setString(2, coupon.getCode());
            pstmt.setDate(3, Date.valueOf(coupon.getDateExpiration()));
            pstmt.setBoolean(4, coupon.isActif());
            pstmt.setDouble(5, coupon.getMontantMinimum());
            pstmt.setDouble(6, coupon.getValeurReduction());
            pstmt.setDouble(7, coupon.getPourcentage());
            pstmt.setInt(8, coupon.getClientId());
            pstmt.setInt(9, coupon.getId());

            int rows = pstmt.executeUpdate();
            System.out.println("✅ Coupon mis à jour");
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Supprimer un coupon
    public boolean deleteCoupon(int id) {
        String sql = "DELETE FROM coupon WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            System.out.println("✅ Coupon supprimé");
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Valider un coupon pour une commande d'un client spécifique
    public boolean validerCoupon(String code, double montantCommande, int clientId) {
        String sql = "SELECT * FROM coupon WHERE code = ? AND client_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, code);
            pstmt.setInt(2, clientId);
            ResultSet rs = pstmt.executeQuery();

            if (!rs.next()) {
                System.out.println("❌ Coupon introuvable ou n'appartient pas au client : " + code);
                return false;
            }

            Coupon coupon = new Coupon(
                    rs.getInt("id"),
                    rs.getString("type"),
                    rs.getString("code"),
                    rs.getTimestamp("date_creation").toLocalDateTime(),
                    rs.getDate("date_expiration").toLocalDate(),
                    rs.getBoolean("actif"),
                    rs.getDouble("montant_minimum"),
                    rs.getDouble("valeur_reduction"),
                    rs.getDouble("pourcentage"),
                    rs.getInt("client_id")
            );

            if (!coupon.isValide()) {
                System.out.println("❌ Coupon invalide ou expiré : " + code);
                return false;
            }

            if (montantCommande < coupon.getMontantMinimum()) {
                System.out.println("❌ Montant minimum non atteint pour le coupon : " + code);
                return false;
            }

            System.out.println("✅ Coupon valide : " + code + " pour client ID: " + clientId);
            return true;

        } catch (SQLException e) {
            System.out.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}