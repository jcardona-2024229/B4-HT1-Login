package org.jonatancardona.system.controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.sql.SQLException;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.jonatancardona.system.service.UserService;

public class LoginController {

    @FXML
    private TextField txtUsuario;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Label lblMensaje;

    private final UserService userService;

    public LoginController() {
        userService = new UserService();
    }

    @FXML
    private void iniciarSesion() {

        String usuario = txtUsuario.getText().trim();
        String password = txtPassword.getText();

        if (usuario.isEmpty() || password.isEmpty()) {
            mostrarMensaje("Completa todos los campos.");
            return;
        }

        try {

            boolean accesoPermitido =
                    userService.login(usuario, password);

            if (accesoPermitido) {
                mostrarMensaje("Inicio de sesión correcto.");
            } else {
                mostrarMensaje("Usuario o contraseña incorrectos.");
            }

        } catch (SQLException e) {

            mostrarMensaje("No se pudo conectar con la base de datos.");
            e.printStackTrace();
        }
    }

    @FXML
    private void limpiarCampos() {

        txtUsuario.clear();
        txtPassword.clear();
        lblMensaje.setText("");
    }

    private void mostrarMensaje(String mensaje) {
        lblMensaje.setText(mensaje);
    }
    // Agregar dentro de la clase LoginController:
@FXML
private void irARegistro() {
    try {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/org/jonatancardona/system/view/RegisterView.fxml")
        );

        Parent root = loader.load();
        Scene scene = new Scene(root);

        Stage stage = (Stage) txtUsuario.getScene().getWindow();
        stage.setTitle("Jonatan System - Registro");
        stage.setScene(scene);
        stage.show();

    } catch (Exception e) {
        mostrarMensaje("No se pudo abrir el registro.");
        e.printStackTrace();
    }
}
}