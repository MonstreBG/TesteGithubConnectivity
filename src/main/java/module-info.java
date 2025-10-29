module com.example.projet_stock {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.projet_stock to javafx.fxml;
    exports com.example.projet_stock;
}