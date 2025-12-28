package org.example.services;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.example.models.Artiste;
import org.example.models.Categorie;
import org.example.models.Oeuvre;

public class MockDataService {
    private static MockDataService instance;
    private final ObservableList<Oeuvre> oeuvres = FXCollections.observableArrayList();
    private final ObservableList<Artiste> artistes = FXCollections.observableArrayList();
    private final ObservableList<Categorie> categories = FXCollections.observableArrayList();

    private MockDataService() {
        initialiserDonneesTest();
    }

    public static synchronized MockDataService getInstance() {
        if (instance == null) {
            instance = new MockDataService();
        }
        return instance;
    }

    private void initialiserDonneesTest() {
        // Création des catégories
        Categorie peinture = new Categorie(1, "Peinture", null);
        Categorie sculpture = new Categorie(2, "Sculpture", null);
        Categorie photo = new Categorie(3, "Photographie", null);
        categories.addAll(peinture, sculpture, photo);

        // Création des artistes
        Artiste artiste1 = new Artiste(1, "Dupont", "Jean", null, "France", "Peintre contemporain");
        Artiste artiste2 = new Artiste(2, "Martin", "Sophie", null, "Belgique", "Sculptrice moderne");
        artistes.addAll(artiste1, artiste2);

        // Création des œuvres
        oeuvres.addAll(
            new Oeuvre(1, "Soleil Couchant", 2020, "80x120 cm", 1500.0, 
                      "@../../resources/images/placeholder.jpg", artiste1, peinture),
            new Oeuvre(2, "L'Éveil", 2021, "50x70 cm", 2300.0, 
                      "@../../resources/images/placeholder.jpg", artiste2, sculpture),
            new Oeuvre(3, "Nuit Étoilée", 2022, "90x60 cm", 3200.0,
                      "@../../resources/images/placeholder.jpg", artiste1, peinture)
        );
    }

    public ObservableList<Oeuvre> getOeuvres() {
        return FXCollections.unmodifiableObservableList(oeuvres);
    }

    public ObservableList<Artiste> getArtistes() {
        return FXCollections.unmodifiableObservableList(artistes);
    }

    public ObservableList<Categorie> getCategories() {
        return FXCollections.unmodifiableObservableList(categories);
    }
}
