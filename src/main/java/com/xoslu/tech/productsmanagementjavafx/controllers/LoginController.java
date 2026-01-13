package com.xoslu.tech.productsmanagementjavafx.controllers;

import com.xoslu.tech.productsmanagementjavafx.entities.User;
import com.xoslu.tech.productsmanagementjavafx.services.UserService;
import com.xoslu.tech.productsmanagementjavafx.services.impl.UserServiceImpl;
import com.xoslu.tech.productsmanagementjavafx.tools.Notification;
import com.xoslu.tech.productsmanagementjavafx.tools.Outils;
import com.xoslu.tech.productsmanagementjavafx.tools.Utils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import tray.notification.NotificationType;

public class LoginController {

    private UserService userService = new UserServiceImpl();

    @FXML
    private PasswordField passwordTfd;

    @FXML
    private TextField usernameTfd;

    @FXML
    void login(ActionEvent event) {
        String username = usernameTfd.getText();
        String password = passwordTfd.getText();
        if (username.isEmpty() || password.isEmpty()){
            //Notification.showAlert(Alert.AlertType.ERROR, "Erreur", "Veuillez remplir tous les champs");
            Notification.showNotification(NotificationType.ERROR, "Erreur", "Veuillez remplir tous les champs");
        } else {
            try {
                User user = userService.getUserByUsername(username);
                if (user != null && Utils.checkPassword(password, user.getPassword())) {
                    Outils.load(event, "Accueil", "/pages/products.fxml");
                    Notification.showNotification(NotificationType.SUCCESS, "Succés", "Bienvenue, " + user.getFirstName());
                } else
                    Notification.showNotification(NotificationType.ERROR, "Erreur", "Username et/ou Password incorrects");
            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }
}
