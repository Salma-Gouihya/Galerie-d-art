package org.example.controllers;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.image.Image;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.geometry.Pos;
import org.example.services.MockDataService;
import org.example.models.Oeuvre;

import java.net.URL;
import java.util.ResourceBundle;

public class HomeViewController implements Initializable {
    @FXML private ScrollPane scrollPane;
    @FXML private VBox contentBox;
    
    private final MockDataService dataService = MockDataService.getInstance();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            // Vérifier que les éléments de l'interface sont bien initialisés
            if (scrollPane == null) {
                System.err.println("ERREUR: Le ScrollPane n'a pas été correctement injecté par FXML");
                return;
            }
            
            if (contentBox == null) {
                System.err.println("ERREUR: Le VBox contentBox n'a pas été correctement injecté par FXML");
                return;
            }
            
            // Configurer le scroll pane
            scrollPane.setFitToWidth(true);
            scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
            
            // Charger les données
            chargerOeuvres();
            
        } catch (Exception e) {
            System.err.println("ERREUR lors de l'initialisation de HomeViewController:");
            e.printStackTrace();
        }
    }
    
    private void chargerOeuvres() {
        // Créer un conteneur pour les cartes d'œuvres
        HBox oeuvresContainer = new HBox(20);
        oeuvresContainer.getStyleClass().add("oeuvres-container");
        
        // Ajouter des cartes pour chaque œuvre
        for (Oeuvre oeuvre : dataService.getOeuvres()) {
            oeuvresContainer.getChildren().add(creerCarteOeuvre(oeuvre));
        }
        
        // Configurer le conteneur
        oeuvresContainer.setAlignment(Pos.TOP_CENTER);
        oeuvresContainer.setFillHeight(true);
        
        // Ajouter le conteneur au contenu
        VBox.setVgrow(oeuvresContainer, Priority.ALWAYS);
        
        // Vider le contenu existant et ajouter le nouveau conteneur
        contentBox.getChildren().clear();
        
        // Ajouter la bannière
        contentBox.getChildren().add(creerBanniere());
        
        // Ajouter le titre de la section
        Label titreSection = new Label("Nos Dernières Œuvres");
        titreSection.getStyleClass().add("section-title");
        contentBox.getChildren().add(titreSection);
        
        // Ajouter le conteneur d'œuvres
        contentBox.getChildren().add(oeuvresContainer);
        
        // Ajouter un espace en bas
        Region espaceBas = new Region();
        espaceBas.setPrefHeight(50);
        contentBox.getChildren().add(espaceBas);
    }
    
    private VBox creerBanniere() {
        VBox banniere = new VBox(20);
        banniere.getStyleClass().add("hero-banner");
        banniere.setAlignment(Pos.CENTER);
        
        Label titre = new Label("Découvrez l'Art sous un Nouveau Jour");
        titre.getStyleClass().add("hero-title");
        
        Label sousTitre = new Label("Explorez notre collection exclusive d'œuvres d'art contemporain");
        sousTitre.getStyleClass().add("hero-subtitle");
        
        banniere.getChildren().addAll(titre, sousTitre);
        
        return banniere;
    }
    
    private VBox creerCarteOeuvre(Oeuvre oeuvre) {
        VBox carte = new VBox(12);
        carte.getStyleClass().add("oeuvre-card");
        carte.setAlignment(Pos.TOP_CENTER);
        carte.setPrefWidth(250);
        
        // Image de l'œuvre
        ImageView imageView = new ImageView();
        try {
            // Essayer de charger l'image de l'œuvre, sinon utiliser une image par défaut
            String imagePath = oeuvre.getCheminImage() != null ? 
                oeuvre.getCheminImage() : 
                "/images/placeholder.jpg";
                
            Image image = new Image(getClass().getResourceAsStream(imagePath));
            imageView.setImage(image);
            imageView.setFitWidth(220);
            imageView.setFitHeight(180);
            imageView.setPreserveRatio(true);
            imageView.setSmooth(true);
            imageView.setCache(true);
        } catch (Exception e) {
            System.err.println("Erreur de chargement de l'image: " + e.getMessage());
            // Utiliser une image par défaut en cas d'erreur
            try {
                Image image = new Image(getClass().getResourceAsStream("/images/placeholder.jpg"));
                imageView.setImage(image);
                imageView.setFitWidth(220);
                imageView.setFitHeight(180);
                imageView.setPreserveRatio(true);
            } catch (Exception ex) {
                System.err.println("Impossible de charger l'image par défaut: " + ex.getMessage());
            }
        }
        
        // Conteneur pour les détails
        VBox detailsBox = new VBox(6);
        detailsBox.setAlignment(Pos.CENTER_LEFT);
        detailsBox.setMaxWidth(Double.MAX_VALUE);
        
        // Titre de l'œuvre
        Label titreLabel = new Label(oeuvre.getTitre());
        titreLabel.getStyleClass().add("oeuvre-title");
        titreLabel.setWrapText(true);
        titreLabel.setMaxWidth(220);
        
        // Nom de l'artiste
        String nomArtiste = oeuvre.getArtiste() != null ? 
            "Par " + oeuvre.getArtiste().getPrenom() + " " + oeuvre.getArtiste().getNom() :
            "Artiste inconnu";
        Label artisteLabel = new Label(nomArtiste);
        artisteLabel.getStyleClass().add("oeuvre-artist");
        
        // Prix
        Label prixLabel = new Label(String.format("%.2f €", oeuvre.getPrix()));
        prixLabel.getStyleClass().add("oeuvre-price");
        
        // Bouton d'ajout au panier
        javafx.scene.control.Button ajouterPanierBtn = new javafx.scene.control.Button("Ajouter au panier");
        ajouterPanierBtn.getStyleClass().add("add-to-cart-button");
        ajouterPanierBtn.setMaxWidth(Double.MAX_VALUE);
        
        // Ajout des éléments à la carte
        detailsBox.getChildren().addAll(titreLabel, artisteLabel, prixLabel, ajouterPanierBtn);
        
        // Ajout de l'image et des détails à la carte
        carte.getChildren().addAll(imageView, detailsBox);
        
        return carte;
    }
}
