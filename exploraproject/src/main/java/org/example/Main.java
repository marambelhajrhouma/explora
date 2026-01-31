package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.config.DatabaseConnection;
import org.example.dao.ActiviteDAO;
import org.example.dao.PlanningDAO;
import org.example.entities.Activite;
import org.example.entities.Planning;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class Main extends Application {

    private TextArea textArea;
    private ActiviteDAO activiteDAO = new ActiviteDAO();
    private PlanningDAO planningDAO = new PlanningDAO();

    @Override
    public void start(Stage stage) {
        // Test de connexion au démarrage
        DatabaseConnection.testConnection();

        textArea = new TextArea();
        textArea.setEditable(false);
        textArea.setPrefHeight(300);

        Button btnTestConnexion = new Button("🔌 Tester Connexion");
        Button btnAfficherActivites = new Button("📋 Afficher Activités");
        Button btnAfficherPlannings = new Button("📅 Afficher Plannings");
        Button btnAjouterActivite = new Button("➕ Ajouter Activité Test");

        btnTestConnexion.setOnAction(e -> {
            boolean success = DatabaseConnection.testConnection();
            textArea.setText(success ? "✅ Connexion réussie !" : "❌ Connexion échouée !");
        });

        btnAfficherActivites.setOnAction(e -> {
            List<Activite> activites = activiteDAO.getAllActivites();
            StringBuilder sb = new StringBuilder("📋 LISTE DES ACTIVITÉS\n\n");
            for (Activite a : activites) {
                sb.append("ID: ").append(a.getIdActivite())
                        .append(" | Nom: ").append(a.getNom())
                        .append(" | Ville: ").append(a.getVille())
                        .append(" | Prix: ").append(a.getPrix()).append(" DT\n");
            }
            textArea.setText(sb.toString());
        });

        btnAfficherPlannings.setOnAction(e -> {
            List<Planning> plannings = planningDAO.getAllPlannings();
            StringBuilder sb = new StringBuilder("📅 LISTE DES PLANNINGS\n\n");
            for (Planning p : plannings) {
                sb.append("ID: ").append(p.getIdPlanning())
                        .append(" | Date: ").append(p.getDateActivite())
                        .append(" | Heure: ").append(p.getHeureDebut())
                        .append(" - ").append(p.getHeureFin());
                if (p.getActivite() != null) {
                    sb.append(" | Activité: ").append(p.getActivite().getNom());
                }
                sb.append("\n");
            }
            textArea.setText(sb.toString());
        });

        btnAjouterActivite.setOnAction(e -> {
            Activite nouvelleActivite = new Activite(
                    "Test Activité",
                    "Description de test",
                    "Culture",
                    "Visite",
                    "Tunis",
                    "Centre-ville",
                    15.50,
                    90,
                    "test.jpg"
            );
            boolean success = activiteDAO.addActivite(nouvelleActivite);
            textArea.setText(success ? "✅ Activité ajoutée avec succès !" : "❌ Erreur lors de l'ajout");
        });

        VBox root = new VBox(10);
        root.setPadding(new Insets(15));
        root.getChildren().addAll(
                btnTestConnexion,
                btnAfficherActivites,
                btnAfficherPlannings,
                btnAjouterActivite,
                textArea
        );

        Scene scene = new Scene(root, 600, 500);
        stage.setTitle("Explora Project - Test MySQL");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}