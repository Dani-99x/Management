module com.xoslu.tech.productsmanagementjavafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires static lombok;
    requires jbcrypt;
    requires jdk.jshell;
    requires TrayNotification;


    opens com.xoslu.tech.productsmanagementjavafx to javafx.fxml;
    exports com.xoslu.tech.productsmanagementjavafx;
    opens com.xoslu.tech.productsmanagementjavafx.controllers to javafx.fxml;
    exports com.xoslu.tech.productsmanagementjavafx.controllers;
}