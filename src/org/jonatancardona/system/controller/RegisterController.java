package org.jonatancardona.system.controller;

import java.sql.SQLException;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.jonatancardona.system.model.User;
import org.jonatancardona.system.service.UserService;

public class RegisterController {

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtApellido;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtUsuario;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Label lblMensaje;

    private final UserService userService;

    public RegisterController() {
        userService = new UserService();
    }

    @FXML
    private void registrarUsuario() {

        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String email = txtEmail.getText().trim();
        String usuario = txtUsuario.getText().trim();
        String password = txtPassword.getText();

        if (nombre.isEmpty() || apellido.isEmpty() || email.isEmpty()
                || usuario.isEmpty() || password.isEmpty()) {
            mostrarMensaje("Completa todos los campos.");
            return;
        }

        if (!email.contains("@") || !email.contains(".")) {
            mostrarMensaje("Ingresa un correo válido.");
            return;
        }

        User nuevoUsuario = new User(email, nombre, apellido, password, usuario);

        try {

            boolean registrado = userService.register(nuevoUsuario);

            if (registrado) {
                mostrarMensaje("Usuario registrado correctamente.");
                limpiarCampos();
            } else {
                mostrarMensaje("El usuario o correo ya existe.");
            }

        } catch (SQLException e) {

            mostrarMensaje("No se pudo conectar con la base de datos.");
            e.printStackTrace();
        }
    }

    @FXML
    private void irALogin() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/org/jonatancardona/system/view/LoginView.fxml")
            );

            Parent root = loader.load();
            Scene scene = new Scene(root);

            Stage stage = (Stage) txtNombre.getScene().getWindow();
            stage.setTitle("Jonatan System - Login");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            mostrarMensaje("No se pudo abrir el login.");
            e.printStackTrace();
        }
    }

    @FXML
    private void limpiarCampos() {
        txtNombre.clear();
        txtApellido.clear();
        txtEmail.clear();
        txtUsuario.clear();
        txtPassword.clear();
    }

    private void mostrarMensaje(String mensaje) {
        lblMensaje.setText(mensaje);
    }
}