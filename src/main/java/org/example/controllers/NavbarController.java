package org.example.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.util.Objects;

public class NavbarController {
    @FXML
    private Button homeButton;
    @FXML
    private Button galleryButton;
    @FXML
    private Button artistsButton;
    @FXML
    private Button cartButton;
    @FXML
    private Button loginButton;
    
    @FXML
    private ImageView cartImageView;

    @FXML
    public void initialize() {
        try {
            // Essayer de charger l'image du panier
            String imagePath = "/images/cart.png";
            Image cartImage = new Image(Objects.requireNonNull(getClass().getResourceAsStream(imagePath)));
            
            // Si l'image est chargée avec succès, l'ajouter au bouton
            if (cartImage != null) {
                cartImageView.setImage(cartImage);
            }
        } catch (Exception e) {
            System.err.println("Impossible de charger l'image du panier : " + e.getMessage());
            // Ne pas afficher d'image si le chargement échoue
            cartImageView.setVisible(false);
        }
    }

    @FXML
    private void navigateToHome() {
        // Implémentez la navigation vers la page d'accueil
        System.out.println("Navigation vers l'accueil");
    }

    @FXML
    private void navigateToGallery() {
        // Implémentez la navigation vers la galerie
        System.out.println("Navigation vers la galerie");
    }

    @FXML
    private void navigateToArtists() {
        // Implémentez la navigation vers la page des artistes
        System.out.println("Navigation vers les artistes");
    }

    @FXML
    private void navigateToCart() {
        // Implémentez la navigation vers le panier
        System.out.println("Navigation vers le panier");
    }

    @FXML
    private void navigateToLogin() {
        // Implémentez la navigation vers la page de connexion
        System.out.println("Navigation vers la page de connexion");
    }
}
