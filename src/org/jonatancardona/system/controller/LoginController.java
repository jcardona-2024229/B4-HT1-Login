package org.jonatancardona.system.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML
    private TextField txtUsuario;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Label lblMensaje;

    @FXML
    private void iniciarSesion() {

        String usuario = txtUsuario.getText().trim();
        String password = txtPassword.getText();

        if (usuario.isEmpty() || password.isEmpty()) {
            lblMensaje.setText("Completa todos los campos.");
            return;
        }

        // Temporalmente comprobamos las credenciales de prueba.
        // Después lo conectaremos con MySQL.
        if (usuario.equals("admin") && password.equals("1234")) {
            lblMensaje.setText("Inicio de sesión correcto.");
        } else {
            lblMensaje.setText("Usuario o contraseña incorrectos.");
        }
    }

    @FXML
    private void limpiarCampos() {
        txtUsuario.clear();
        txtPassword.clear();
        lblMensaje.setText("");
    }
}