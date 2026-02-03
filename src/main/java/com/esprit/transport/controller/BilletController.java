package com.esprit.transport.controller;

import com.esprit.transport.dao.BilletDAO;
import com.esprit.transport.dao.TransportDAO;
import com.esprit.transport.model.Billet;
import com.esprit.transport.model.Transport;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.client.j2se.MatrixToImageWriter;

import java.io.File;
import java.io.FileInputStream;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

public class BilletController {

    @FXML private TableView<Billet> billetTable;
    @FXML private TableColumn<Billet, Integer> colId;
    @FXML private TableColumn<Billet, Integer> colTransportId;
    @FXML private TableColumn<Billet, Integer> colUserId;
    @FXML private TableColumn<Billet, Integer> colVoyageId;
    @FXML private TableColumn<Billet, Integer> colNombrePlaces;
    @FXML private TableColumn<Billet, Double> colPrixTotal;
    @FXML private TableColumn<Billet, LocalDate> colDateReservation;
    @FXML private TableColumn<Billet, String> colStatut;

    @FXML private TextField transportIdField;
    @FXML private TextField userIdField;
    @FXML private TextField voyageIdField;
    @FXML private TextField nombrePlacesField;
    @FXML private TextField prixTotalField;
    @FXML private DatePicker dateReservationPicker;
    @FXML private ComboBox<String> statutComboBox;

    @FXML private TextField searchField;
    @FXML private ComboBox<String> triComboBox;
    @FXML private ComboBox<String> filtreStatutComboBox;

    @FXML private Label infoTransportLabel;
    @FXML private Button calculerPrixButton;
    @FXML private ImageView qrImageView;

    private ObservableList<Billet> billetList = FXCollections.observableArrayList();
    private ObservableList<Billet> filteredList = FXCollections.observableArrayList();
    private BilletDAO billetDAO = new BilletDAO();
    private TransportDAO transportDAO = new TransportDAO();

    @FXML
    public void initialize() {
        configurerColonnes();
        configurerComboBoxes();
        configurerListeners();
        chargerBillets();
    }

    private void configurerColonnes() {
        colId.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getId()).asObject());
        colTransportId.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getTransportId()).asObject());
        colUserId.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getUserId()).asObject());
        colVoyageId.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getVoyageId()).asObject());
        colNombrePlaces.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getNombrePlaces()).asObject());
        colPrixTotal.setCellValueFactory(data ->
                new javafx.beans.property.SimpleDoubleProperty(data.getValue().getPrixTotal()).asObject());
        colDateReservation.setCellValueFactory(data ->
                new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getDateReservation()));
        colStatut.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getStatut()));

        billetTable.setItems(billetList);
    }

    private void configurerComboBoxes() {
        statutComboBox.setItems(FXCollections.observableArrayList(
                "EN_ATTENTE", "PAYE", "CONFIRME", "ANNULE"
        ));
        statutComboBox.setValue("EN_ATTENTE");

        filtreStatutComboBox.setItems(FXCollections.observableArrayList(
                "TOUS", "EN_ATTENTE", "PAYE", "CONFIRME", "ANNULE"
        ));
        filtreStatutComboBox.setValue("TOUS");

        triComboBox.setItems(FXCollections.observableArrayList(
                "ID", "Transport ID", "User ID", "Voyage ID",
                "Nombre de places", "Prix total", "Date de réservation", "Statut"
        ));
    }

    private void configurerListeners() {
        billetTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSelection, newSelection) -> {
                    if (newSelection != null) {
                        remplirFormulaire(newSelection);
                        afficherQRCode(newSelection);
                    }
                }
        );

        transportIdField.textProperty().addListener((obs, oldVal, newVal) -> {
            afficherInfoTransport();
        });
    }

    private void chargerBillets() {
        System.out.println("=== DÉBUT CHARGEMENT BILLETS ===");

        billetList.clear();
        List<Billet> billets = billetDAO.getAll();

        System.out.println("Billets récupérés de la BD: " + billets.size());

        for (Billet b : billets) {
            System.out.println("  - Billet #" + b.getId() +
                    " | Transport: " + b.getTransportId() +
                    " | User: " + b.getUserId() +
                    " | Voyage: " + b.getVoyageId() +
                    " | Places: " + b.getNombrePlaces() +
                    " | Prix: " + b.getPrixTotal() +
                    " | Date: " + b.getDateReservation() +
                    " | Statut: " + b.getStatut());
        }

        billetList.addAll(billets);

        System.out.println("Taille de billetList après ajout: " + billetList.size());
        System.out.println("Items dans le TableView: " + billetTable.getItems().size());
        System.out.println("=== FIN CHARGEMENT ===");
    }

    private void remplirFormulaire(Billet b) {
        transportIdField.setText(String.valueOf(b.getTransportId()));
        userIdField.setText(String.valueOf(b.getUserId()));
        voyageIdField.setText(String.valueOf(b.getVoyageId()));
        nombrePlacesField.setText(String.valueOf(b.getNombrePlaces()));
        prixTotalField.setText(String.valueOf(b.getPrixTotal()));
        dateReservationPicker.setValue(b.getDateReservation());
        statutComboBox.setValue(b.getStatut());
    }

    private void afficherInfoTransport() {
        try {
            int transportId = Integer.parseInt(transportIdField.getText().trim());
            Transport t = transportDAO.getById(transportId);

            if (t != null) {
                String info = String.format("%s | %s → %s | Prix: %.2f DT | Places dispo: %d",
                        t.getType(), t.getOrigine(), t.getDestination(),
                        t.getPrix(), t.getPlacesDisponibles());
                infoTransportLabel.setText(info);
                infoTransportLabel.setStyle("-fx-text-fill: green;");
            } else {
                infoTransportLabel.setText("Transport introuvable");
                infoTransportLabel.setStyle("-fx-text-fill: red;");
            }
        } catch (NumberFormatException e) {
            infoTransportLabel.setText("Sélectionnez un transport...");
            infoTransportLabel.setStyle("-fx-text-fill: gray;");
        }
    }

    @FXML
    private void calculerPrix() {
        try {
            String transportIdText = transportIdField.getText().trim();
            String nombrePlacesText = nombrePlacesField.getText().trim();

            if (transportIdText.isEmpty() || nombrePlacesText.isEmpty()) {
                showAlert("Attention", "Remplissez Transport ID et Nombre de places", Alert.AlertType.WARNING);
                return;
            }

            int transportId = Integer.parseInt(transportIdText);
            int nombrePlaces = Integer.parseInt(nombrePlacesText);

            Transport t = transportDAO.getById(transportId);
            if (t != null) {
                double prixTotal = t.getPrix() * nombrePlaces;
                prixTotalField.setText(String.format("%.2f", prixTotal));
            } else {
                showAlert("Erreur", "Transport introuvable", Alert.AlertType.ERROR);
            }
        } catch (NumberFormatException e) {
            showAlert("Erreur", "Transport ID et Nombre de places doivent être numériques", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void ajouterBillet() {
        System.out.println("=== DÉBUT AJOUT BILLET ===");

        if (!validerFormulaire()) {
            System.out.println("❌ Validation échouée");
            return;
        }

        try {
            int transportId = Integer.parseInt(transportIdField.getText().trim());
            int nombrePlaces = Integer.parseInt(nombrePlacesField.getText().trim());

            // Vérifier disponibilité
            if (!transportDAO.verifierDisponibilite(transportId, nombrePlaces)) {
                showAlert("Erreur", "Pas assez de places disponibles", Alert.AlertType.ERROR);
                return;
            }

            // Créer le billet
            Billet b = creerBilletDepuisFormulaire();
            System.out.println("Billet créé: " + b);

            // Ajouter en BD
            billetDAO.add(b);

            // Décrémenter places
            transportDAO.diminuerPlaces(transportId, nombrePlaces);

            // Recharger
            chargerBillets();
            clearFields();

            showAlert("Succès", "Billet réservé avec succès", Alert.AlertType.INFORMATION);
            System.out.println("✓ AJOUT RÉUSSI");

        } catch (NumberFormatException e) {
            showAlert("Erreur", "Erreur format numérique: " + e.getMessage(), Alert.AlertType.ERROR);
            e.printStackTrace();
        } catch (Exception e) {
            showAlert("Erreur", "Erreur: " + e.getMessage(), Alert.AlertType.ERROR);
            e.printStackTrace();
        }
    }

    @FXML
    private void modifierBillet() {
        Billet selected = billetTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Attention", "Sélectionnez un billet", Alert.AlertType.WARNING);
            return;
        }

        if (!validerFormulaire()) return;

        try {
            Billet b = creerBilletDepuisFormulaire();
            b.setId(selected.getId());
            billetDAO.update(b);
            chargerBillets();
            clearFields();
            showAlert("Succès", "Billet modifié", Alert.AlertType.INFORMATION);
        } catch (Exception e) {
            showAlert("Erreur", "Erreur: " + e.getMessage(), Alert.AlertType.ERROR);
            e.printStackTrace();
        }
    }

    @FXML
    private void supprimerBillet() {
        Billet selected = billetTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Attention", "Sélectionnez un billet", Alert.AlertType.WARNING);
            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Confirmation");
        confirmation.setHeaderText("Annuler cette réservation ?");

        if (confirmation.showAndWait().get() == ButtonType.OK) {
            transportDAO.augmenterPlaces(selected.getTransportId(), selected.getNombrePlaces());
            billetDAO.delete(selected.getId());
            chargerBillets();
            clearFields();
            qrImageView.setImage(null);
            showAlert("Succès", "Réservation annulée", Alert.AlertType.INFORMATION);
        }
    }

    @FXML
    private void changerStatut() {
        Billet selected = billetTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Attention", "Sélectionnez un billet", Alert.AlertType.WARNING);
            return;
        }

        String nouveauStatut = statutComboBox.getValue();
        billetDAO.changerStatut(selected.getId(), nouveauStatut);
        chargerBillets();
        showAlert("Succès", "Statut changé en: " + nouveauStatut, Alert.AlertType.INFORMATION);
    }

    @FXML
    private void rechercherBillet() {
        String searchText = searchField.getText().toLowerCase().trim();
        if (searchText.isEmpty()) {
            showAlert("Attention", "Entrez un texte", Alert.AlertType.WARNING);
            return;
        }

        filteredList.clear();
        for (Billet b : billetList) {
            if (matchRecherche(b, searchText)) {
                filteredList.add(b);
            }
        }

        billetTable.setItems(filteredList);
        showAlert("Information", filteredList.size() + " résultat(s)", Alert.AlertType.INFORMATION);
    }

    private boolean matchRecherche(Billet b, String searchText) {
        return String.valueOf(b.getId()).contains(searchText) ||
                String.valueOf(b.getTransportId()).contains(searchText) ||
                String.valueOf(b.getUserId()).contains(searchText) ||
                String.valueOf(b.getVoyageId()).contains(searchText) ||
                (b.getStatut() != null && b.getStatut().toLowerCase().contains(searchText));
    }

    @FXML
    private void filtrerParStatut() {
        String statut = filtreStatutComboBox.getValue();

        if ("TOUS".equals(statut)) {
            billetTable.setItems(billetList);
        } else {
            filteredList.clear();
            filteredList.addAll(billetDAO.getByStatut(statut));
            billetTable.setItems(filteredList);
        }
    }

    @FXML
    private void reinitialiserRecherche() {
        searchField.clear();
        filtreStatutComboBox.setValue("TOUS");
        billetTable.setItems(billetList);
        showAlert("Information", "Affichage réinitialisé", Alert.AlertType.INFORMATION);
    }

    @FXML
    private void trierCroissant() {
        appliquerTri(false);
    }

    @FXML
    private void trierDecroissant() {
        appliquerTri(true);
    }

    private void appliquerTri(boolean decroissant) {
        String critere = triComboBox.getValue();
        if (critere == null) {
            showAlert("Attention", "Sélectionnez un critère", Alert.AlertType.WARNING);
            return;
        }

        ObservableList<Billet> liste = billetTable.getItems();
        Comparator<Billet> comp = getComparator(critere);

        if (comp != null) {
            if (decroissant) comp = comp.reversed();
            FXCollections.sort(liste, comp);
            billetTable.refresh();
            showAlert("Information", "Tri appliqué", Alert.AlertType.INFORMATION);
        }
    }

    private Comparator<Billet> getComparator(String critere) {
        switch (critere) {
            case "ID": return Comparator.comparingInt(Billet::getId);
            case "Transport ID": return Comparator.comparingInt(Billet::getTransportId);
            case "User ID": return Comparator.comparingInt(Billet::getUserId);
            case "Voyage ID": return Comparator.comparingInt(Billet::getVoyageId);
            case "Nombre de places": return Comparator.comparingInt(Billet::getNombrePlaces);
            case "Prix total": return Comparator.comparingDouble(Billet::getPrixTotal);
            case "Date de réservation": return Comparator.comparing(Billet::getDateReservation,
                    Comparator.nullsLast(Comparator.naturalOrder()));
            case "Statut": return Comparator.comparing(Billet::getStatut,
                    Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER));
            default: return null;
        }
    }

    private void afficherQRCode(Billet b) {
        try {
            Transport t = transportDAO.getById(b.getTransportId());

            String contenu = String.format(
                    "BILLET #%d\n" +
                            "Transport: %s\n" +
                            "Trajet: %s → %s\n" +
                            "Places: %d\n" +
                            "Prix: %.2f DT\n" +
                            "Date: %s\n" +
                            "Statut: %s",
                    b.getId(),
                    t != null ? t.getType() : "N/A",
                    t != null ? t.getOrigine() : "N/A",
                    t != null ? t.getDestination() : "N/A",
                    b.getNombrePlaces(),
                    b.getPrixTotal(),
                    b.getDateReservation(),
                    b.getStatut()
            );

            QRCodeWriter writer = new QRCodeWriter();
            BitMatrix matrix = writer.encode(contenu, BarcodeFormat.QR_CODE, 150, 150);

            String fileName = "qr_billet_" + b.getId() + ".png";
            File file = new File(fileName);

            MatrixToImageWriter.writeToPath(matrix, "PNG", Path.of(file.getAbsolutePath()));
            qrImageView.setImage(new Image(new FileInputStream(file)));

            System.out.println("✓ QR Code généré: " + fileName);

        } catch (Exception e) {
            System.err.println("❌ Erreur QR: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private boolean validerFormulaire() {
        System.out.println("=== VALIDATION ===");

        // Vérifier la date
        if (dateReservationPicker.getValue() == null) {
            showAlert("Erreur", "Sélectionnez une date de réservation", Alert.AlertType.ERROR);
            return false;
        }

        // Vérifier les champs numériques
        try {
            String tId = transportIdField.getText().trim();
            String uId = userIdField.getText().trim();
            String vId = voyageIdField.getText().trim();
            String places = nombrePlacesField.getText().trim();
            String prix = prixTotalField.getText().trim();

            System.out.println("Transport ID: '" + tId + "'");
            System.out.println("User ID: '" + uId + "'");
            System.out.println("Voyage ID: '" + vId + "'");
            System.out.println("Places: '" + places + "'");
            System.out.println("Prix: '" + prix + "'");

            if (tId.isEmpty() || uId.isEmpty() || vId.isEmpty() || places.isEmpty() || prix.isEmpty()) {
                showAlert("Erreur", "Tous les champs doivent être remplis", Alert.AlertType.ERROR);
                return false;
            }

            Integer.parseInt(tId);
            Integer.parseInt(uId);
            Integer.parseInt(vId);
            Integer.parseInt(places);
            Double.parseDouble(prix.replace(",", "."));

            System.out.println("✓ Validation OK");
            return true;

        } catch (NumberFormatException e) {
            showAlert("Erreur", "Valeurs numériques invalides: " + e.getMessage(), Alert.AlertType.ERROR);
            System.err.println("❌ Erreur validation: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    private Billet creerBilletDepuisFormulaire() {
        Billet b = new Billet();
        b.setTransportId(Integer.parseInt(transportIdField.getText().trim()));
        b.setUserId(Integer.parseInt(userIdField.getText().trim()));
        b.setVoyageId(Integer.parseInt(voyageIdField.getText().trim()));
        b.setNombrePlaces(Integer.parseInt(nombrePlacesField.getText().trim()));

        String prixText = prixTotalField.getText().trim().replace(",", ".");
        b.setPrixTotal(Double.parseDouble(prixText));

        b.setDateReservation(dateReservationPicker.getValue());
        b.setStatut(statutComboBox.getValue() != null ? statutComboBox.getValue() : "EN_ATTENTE");

        System.out.println("Billet créé: Transport=" + b.getTransportId() +
                ", User=" + b.getUserId() +
                ", Voyage=" + b.getVoyageId() +
                ", Places=" + b.getNombrePlaces() +
                ", Prix=" + b.getPrixTotal() +
                ", Date=" + b.getDateReservation() +
                ", Statut=" + b.getStatut());

        return b;
    }

    private void clearFields() {
        transportIdField.clear();
        userIdField.clear();
        voyageIdField.clear();
        nombrePlacesField.clear();
        prixTotalField.clear();
        dateReservationPicker.setValue(null);
        statutComboBox.setValue("EN_ATTENTE");
        infoTransportLabel.setText("Sélectionnez un transport...");
        qrImageView.setImage(null);
        billetTable.getSelectionModel().clearSelection();
    }

    private void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}