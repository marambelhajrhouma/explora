package com.esprit.transport.controller;

import com.esprit.transport.dao.TransportDAO;
import com.esprit.transport.model.Transport;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Comparator;

public class TransportController {

    @FXML private TableView<Transport> transportTable;
    @FXML private TableColumn<Transport, Integer> colId;
    @FXML private TableColumn<Transport, String> colType;
    @FXML private TableColumn<Transport, String> colCategorie;
    @FXML private TableColumn<Transport, String> colOrigine;
    @FXML private TableColumn<Transport, String> colDestination;
    @FXML private TableColumn<Transport, LocalDate> colDateDepart;
    @FXML private TableColumn<Transport, LocalDate> colDateArrivee;
    @FXML private TableColumn<Transport, Double> colPrix;
    @FXML private TableColumn<Transport, Integer> colPlaces;
    @FXML private TableColumn<Transport, String> colCompagnie;

    // Champs de formulaire
    @FXML private ComboBox<String> typeComboBox;
    @FXML private ComboBox<String> categorieComboBox;
    @FXML private TextField origineField;
    @FXML private TextField destinationField;
    @FXML private DatePicker dateDepartPicker;
    @FXML private DatePicker dateArriveePicker;
    @FXML private TextField heureDepartField;
    @FXML private TextField heureArriveeField;
    @FXML private TextField prixField;
    @FXML private TextField placesField;
    @FXML private TextField compagnieField;
    @FXML private TextField numeroVolField;

    // Recherche et tri
    @FXML private TextField searchField;
    @FXML private ComboBox<String> triComboBox;
    @FXML private ComboBox<String> filtreCategorieComboBox;

    private ObservableList<Transport> transportList = FXCollections.observableArrayList();
    private ObservableList<Transport> filteredList = FXCollections.observableArrayList();
    private TransportDAO transportDAO = new TransportDAO();

    @FXML
    public void initialize() {
        // Configuration des colonnes
        colId.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getId()).asObject());
        colType.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getType()));
        colCategorie.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getCategorie()));
        colOrigine.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getOrigine()));
        colDestination.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getDestination()));
        colDateDepart.setCellValueFactory(data ->
                new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getDateDepart()));
        colDateArrivee.setCellValueFactory(data ->
                new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getDateArrivee()));
        colPrix.setCellValueFactory(data ->
                new javafx.beans.property.SimpleDoubleProperty(data.getValue().getPrix()).asObject());
        colPlaces.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getPlacesDisponibles()).asObject());
        colCompagnie.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getCompagnie()));

        transportTable.setItems(transportList);

        // Initialiser les ComboBox
        typeComboBox.setItems(FXCollections.observableArrayList(
                "AVION", "TRAIN", "BUS", "VOITURE", "TAXI", "BATEAU"
        ));

        categorieComboBox.setItems(FXCollections.observableArrayList(
                "PRE_VOYAGE", "EN_COURS"
        ));

        filtreCategorieComboBox.setItems(FXCollections.observableArrayList(
                "TOUS", "PRE_VOYAGE", "EN_COURS"
        ));
        filtreCategorieComboBox.setValue("TOUS");

        triComboBox.setItems(FXCollections.observableArrayList(
                "ID", "Type", "Catégorie", "Origine", "Destination",
                "Date de départ", "Prix", "Places disponibles"
        ));

        // Listener pour sélection dans la table
        transportTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSelection, newSelection) -> {
                    if (newSelection != null) {
                        remplirFormulaire(newSelection);
                    }
                }
        );

        // Charger les données
        chargerTransports();
    }

    private void chargerTransports() {
        transportList.clear();
        transportList.addAll(transportDAO.getAll());
        System.out.println("✓ " + transportList.size() + " transport(s) chargé(s)");
    }

    private void remplirFormulaire(Transport t) {
        typeComboBox.setValue(t.getType());
        categorieComboBox.setValue(t.getCategorie());
        origineField.setText(t.getOrigine());
        destinationField.setText(t.getDestination());
        dateDepartPicker.setValue(t.getDateDepart());
        dateArriveePicker.setValue(t.getDateArrivee());
        heureDepartField.setText(t.getHeureDepart() != null ? t.getHeureDepart().toString() : "");
        heureArriveeField.setText(t.getHeureArrivee() != null ? t.getHeureArrivee().toString() : "");
        prixField.setText(String.valueOf(t.getPrix()));
        placesField.setText(String.valueOf(t.getPlacesDisponibles()));
        compagnieField.setText(t.getCompagnie());
        numeroVolField.setText(t.getNumeroVol());
    }

    @FXML
    private void ajouterTransport() {
        if (!validerFormulaire()) return;

        try {
            Transport t = creerTransportDepuisFormulaire();
            transportDAO.add(t);
            chargerTransports();
            clearFields();
            showAlert("Succès", "Transport ajouté avec succès", Alert.AlertType.INFORMATION);
        } catch (Exception e) {
            showAlert("Erreur", "Erreur lors de l'ajout : " + e.getMessage(), Alert.AlertType.ERROR);
            e.printStackTrace();
        }
    }

    @FXML
    private void modifierTransport() {
        Transport selected = transportTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Attention", "Veuillez sélectionner un transport à modifier", Alert.AlertType.WARNING);
            return;
        }

        if (!validerFormulaire()) return;

        try {
            Transport t = creerTransportDepuisFormulaire();
            t.setId(selected.getId());
            transportDAO.update(t);
            chargerTransports();
            clearFields();
            showAlert("Succès", "Transport modifié avec succès", Alert.AlertType.INFORMATION);
        } catch (Exception e) {
            showAlert("Erreur", "Erreur lors de la modification : " + e.getMessage(), Alert.AlertType.ERROR);
            e.printStackTrace();
        }
    }

    @FXML
    private void supprimerTransport() {
        Transport selected = transportTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Attention", "Veuillez sélectionner un transport à supprimer", Alert.AlertType.WARNING);
            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Confirmation");
        confirmation.setHeaderText("Supprimer ce transport ?");
        confirmation.setContentText("Cette action est irréversible.");

        if (confirmation.showAndWait().get() == ButtonType.OK) {
            transportDAO.delete(selected.getId());
            chargerTransports();
            clearFields();
            showAlert("Succès", "Transport supprimé avec succès", Alert.AlertType.INFORMATION);
        }
    }

    @FXML
    private void rechercherTransport() {
        String searchText = searchField.getText().toLowerCase().trim();
        if (searchText.isEmpty()) {
            showAlert("Attention", "Veuillez entrer un texte de recherche", Alert.AlertType.WARNING);
            return;
        }

        filteredList.clear();
        for (Transport t : transportList) {
            if (matchRecherche(t, searchText)) {
                filteredList.add(t);
            }
        }

        transportTable.setItems(filteredList);
        showAlert("Information", filteredList.size() + " résultat(s) trouvé(s)", Alert.AlertType.INFORMATION);
    }

    private boolean matchRecherche(Transport t, String searchText) {
        return (t.getType() != null && t.getType().toLowerCase().contains(searchText)) ||
                (t.getCategorie() != null && t.getCategorie().toLowerCase().contains(searchText)) ||
                (t.getOrigine() != null && t.getOrigine().toLowerCase().contains(searchText)) ||
                (t.getDestination() != null && t.getDestination().toLowerCase().contains(searchText)) ||
                (t.getCompagnie() != null && t.getCompagnie().toLowerCase().contains(searchText)) ||
                String.valueOf(t.getId()).contains(searchText);
    }

    @FXML
    private void filtrerParCategorie() {
        String categorie = filtreCategorieComboBox.getValue();

        if (categorie == null || categorie.equals("TOUS")) {
            transportTable.setItems(transportList);
        } else {
            filteredList.clear();
            filteredList.addAll(transportDAO.getByCategorie(categorie));
            transportTable.setItems(filteredList);
        }
    }

    @FXML
    private void reinitialiserRecherche() {
        searchField.clear();
        filtreCategorieComboBox.setValue("TOUS");
        transportTable.setItems(transportList);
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
        if (critere == null || critere.isEmpty()) {
            showAlert("Attention", "Veuillez sélectionner un critère de tri", Alert.AlertType.WARNING);
            return;
        }

        ObservableList<Transport> listeATrier = transportTable.getItems();
        Comparator<Transport> comparator = getComparator(critere);

        if (comparator != null) {
            if (decroissant) comparator = comparator.reversed();
            FXCollections.sort(listeATrier, comparator);
            transportTable.refresh();
            showAlert("Information", "Tri appliqué", Alert.AlertType.INFORMATION);
        }
    }

    private Comparator<Transport> getComparator(String critere) {
        switch (critere) {
            case "ID": return Comparator.comparingInt(Transport::getId);
            case "Type": return Comparator.comparing(Transport::getType, String.CASE_INSENSITIVE_ORDER);
            case "Catégorie": return Comparator.comparing(Transport::getCategorie,
                    Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER));
            case "Origine": return Comparator.comparing(Transport::getOrigine, String.CASE_INSENSITIVE_ORDER);
            case "Destination": return Comparator.comparing(Transport::getDestination, String.CASE_INSENSITIVE_ORDER);
            case "Date de départ": return Comparator.comparing(Transport::getDateDepart,
                    Comparator.nullsLast(Comparator.naturalOrder()));
            case "Prix": return Comparator.comparingDouble(Transport::getPrix);
            case "Places disponibles": return Comparator.comparingInt(Transport::getPlacesDisponibles);
            default: return null;
        }
    }

    private boolean validerFormulaire() {
        if (typeComboBox.getValue() == null || typeComboBox.getValue().isEmpty()) {
            showAlert("Erreur", "Veuillez sélectionner un type", Alert.AlertType.ERROR);
            return false;
        }
        if (categorieComboBox.getValue() == null || categorieComboBox.getValue().isEmpty()) {
            showAlert("Erreur", "Veuillez sélectionner une catégorie", Alert.AlertType.ERROR);
            return false;
        }
        if (origineField.getText().trim().isEmpty()) {
            showAlert("Erreur", "Veuillez saisir l'origine", Alert.AlertType.ERROR);
            return false;
        }
        if (destinationField.getText().trim().isEmpty()) {
            showAlert("Erreur", "Veuillez saisir la destination", Alert.AlertType.ERROR);
            return false;
        }
        if (dateDepartPicker.getValue() == null) {
            showAlert("Erreur", "Veuillez sélectionner une date de départ", Alert.AlertType.ERROR);
            return false;
        }
        try {
            Double.parseDouble(prixField.getText());
            Integer.parseInt(placesField.getText());
        } catch (NumberFormatException e) {
            showAlert("Erreur", "Le prix et les places doivent être des nombres valides", Alert.AlertType.ERROR);
            return false;
        }
        return true;
    }

    private Transport creerTransportDepuisFormulaire() {
        Transport t = new Transport();
        t.setType(typeComboBox.getValue());
        t.setCategorie(categorieComboBox.getValue());
        t.setOrigine(origineField.getText().trim());
        t.setDestination(destinationField.getText().trim());
        t.setDateDepart(dateDepartPicker.getValue());
        t.setDateArrivee(dateArriveePicker.getValue());

        // Gérer les heures (optionnelles)
        if (!heureDepartField.getText().trim().isEmpty()) {
            t.setHeureDepart(LocalTime.parse(heureDepartField.getText().trim()));
        }
        if (!heureArriveeField.getText().trim().isEmpty()) {
            t.setHeureArrivee(LocalTime.parse(heureArriveeField.getText().trim()));
        }

        t.setPrix(Double.parseDouble(prixField.getText()));
        t.setPlacesDisponibles(Integer.parseInt(placesField.getText()));
        t.setCompagnie(compagnieField.getText().trim());
        t.setNumeroVol(numeroVolField.getText().trim());

        return t;
    }

    private void clearFields() {
        typeComboBox.setValue(null);
        categorieComboBox.setValue(null);
        origineField.clear();
        destinationField.clear();
        dateDepartPicker.setValue(null);
        dateArriveePicker.setValue(null);
        heureDepartField.clear();
        heureArriveeField.clear();
        prixField.clear();
        placesField.clear();
        compagnieField.clear();
        numeroVolField.clear();
        transportTable.getSelectionModel().clearSelection();
    }

    private void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}