package org.example.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/explora_db";
    private static final String USER = "root";  // Changez si nécessaire
    private static final String PASSWORD = "";  // Mettez votre mot de passe MySQL

    private static Connection connection = null;

    // Obtenir une connexion unique (Singleton)
    public static Connection getConnection() {
        if (connection == null) {
            try {
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("✅ Connexion à MySQL réussie !");
            } catch (SQLException e) {
                System.out.println("❌ Erreur de connexion : " + e.getMessage());
                e.printStackTrace();
            }
        }
        return connection;
    }

    // Fermer la connexion
    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("🔒 Connexion fermée.");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    // Tester la connexion
    public static boolean testConnection() {
        try {
            Connection conn = getConnection();
            if (conn != null && !conn.isClosed()) {
                System.out.println("✅ Test de connexion réussi !");
                return true;
            }
        } catch (SQLException e) {
            System.out.println("❌ Test échoué : " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
}