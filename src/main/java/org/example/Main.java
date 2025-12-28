package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    public Main() {
        // Constructeur public vide requis pour JavaFX
    }
    @Override
    public void start(Stage primaryStage) {
        try {
            System.out.println("Démarrage de l'application...");
            
            // Charger le fichier FXML principal
            System.out.println("Chargement de MainView.fxml...");
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/MainView.fxml"));
            Parent root = loader.load();
            
            System.out.println("Création de la scène...");
            Scene scene = new Scene(root, 1200, 800);
            
            // Ajouter la feuille de style
            System.out.println("Chargement des styles CSS...");
            String cssPath = "/css/style.css";
            String cssUrl = getClass().getResource(cssPath).toExternalForm();
            System.out.println("URL du CSS : " + cssUrl);
            scene.getStylesheets().add(cssUrl);
            
            // Configurer la fenêtre
            System.out.println("Configuration de la fenêtre...");
            primaryStage.setTitle("Galerie d'Art Virtuel");
            primaryStage.setScene(scene);
            primaryStage.setMinWidth(1000);
            primaryStage.setMinHeight(700);
            
            System.out.println("Affichage de la fenêtre...");
            primaryStage.show();
            System.out.println("Application démarrée avec succès !");
            
        } catch (Exception e) {
            System.err.println("ERREUR lors du démarrage de l'application :");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        // Vérifier que JavaFX est disponible
        try {
            Class.forName("javafx.application.Application");
            launch(args);
        } catch (ClassNotFoundException e) {
            System.err.println("Erreur: JavaFX n'est pas disponible. Assurez-vous d'utiliser un JDK avec JavaFX intégré ou d'ajouter le module JavaFX au classpath.");
            e.printStackTrace();
        }
    }
}
