module cda.bibliotheque {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens cda.bibliotheque.controller to javafx.fxml;
    opens cda.bibliotheque.controller.Authors to javafx.fxml;
    opens cda.bibliotheque.controller.Books to javafx.fxml;
    opens cda.bibliotheque.controller.Editors to javafx.fxml;
    opens cda.bibliotheque.controller.Clients to javafx.fxml;
    exports cda.bibliotheque;
}
