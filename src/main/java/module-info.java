module com.example.oopworkshop {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires io.github.cdimascio.dotenv.java;

    opens com.example.oopworkshop.controller to javafx.fxml;
    opens com.example.oopworkshop.model to javafx.base;
    exports com.example.oopworkshop.app;
}
