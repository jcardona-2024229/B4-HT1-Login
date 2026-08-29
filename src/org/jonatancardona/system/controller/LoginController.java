package org.jonatancardona.system.controller;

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
}