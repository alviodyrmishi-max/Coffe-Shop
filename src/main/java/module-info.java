module com.example.caffe {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.caffe to javafx.fxml;
    exports com.example.caffe;
}