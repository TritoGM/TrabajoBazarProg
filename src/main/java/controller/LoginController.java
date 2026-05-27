package controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.DBConnection;
import model.Usuario;

public class LoginController {
	
	@FXML
	TextField txtNombre;
	@FXML
	TextField txtContrasenya;
	@FXML
	Button GoSignupBtn;
	@FXML
	public void iniciarSesion(ActionEvent event) {
	    String nombre   = txtNombre.getText().trim();;
	    String password = txtContrasenya.getText().trim();

		System.out.println("Nombre: '" + nombre + "'");
		System.out.println("Password: '" + password + "'");

	    if (nombre.isEmpty() || password.isEmpty()) {
	        mostrarAlerta("Por favor rellena todos los campos");
	        return;
	    }

	    DBConnection dbc = new DBConnection();
	    boolean valido = dbc.verificarLogin(nombre, password);

	    if (valido) {
	        
	        try {
	            FXMLLoader loader = new FXMLLoader(getClass().getResource("/appmain.fxml"));
	            Scene scene = new Scene(loader.load());
	            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
	            stage.setScene(scene);
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    } else {
	        mostrarAlerta("Nombre o contraseña incorrectos");
	    }
	}

	private void mostrarAlerta(String mensaje) {
	    Alert alert = new Alert(Alert.AlertType.ERROR);
	    alert.setTitle("Error de login");
	    alert.setContentText(mensaje);
	    alert.showAndWait();
	}
	@FXML
	public void crearCuenta(ActionEvent event) {
		try {
	        FXMLLoader loader = new FXMLLoader(getClass().getResource("/Registro.fxml"));
	        Scene scene = new Scene(loader.load());
	        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
	        stage.setScene(scene);
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
		
	}
}
