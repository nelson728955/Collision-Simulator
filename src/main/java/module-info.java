module org.example.demo1234 {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.demo1234 to javafx.fxml;
    exports org.example.demo1234;
}