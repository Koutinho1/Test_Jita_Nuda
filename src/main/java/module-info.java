module com.example.knizky {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.knizky to javafx.fxml;
    exports com.example.knizky;
}