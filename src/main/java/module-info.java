module org.example {
    requires transitive javafx.controls;
    requires transitive javafx.fxml;
    requires transitive javafx.graphics;
    
    opens org.example to javafx.fxml, javafx.graphics;
    opens org.example.controllers to javafx.fxml, javafx.graphics;
    opens org.example.models to javafx.base, javafx.fxml, javafx.graphics;
    opens org.example.utils to javafx.fxml, javafx.graphics;
    opens org.example.csv to javafx.base, javafx.graphics;
    opens org.example.services to javafx.fxml, javafx.graphics;
    
    exports org.example;
    exports org.example.controllers;
    exports org.example.models;
    exports org.example.utils;
    exports org.example.csv;
    exports org.example.services;
}

