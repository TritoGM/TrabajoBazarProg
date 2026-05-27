package controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.DBConnection;
import model.Usuario;

public class SignupController {
	@FXML
	TextField txtNombreR;
	@FXML
	TextField txtContrasenyaR;
	@FXML
	public boolean registrar() {
		String sql = "INSERT INTO usuarios (nombre,password,cargo,salario) VALUES (?, ?, ?, ?)";

	    try (Connection conn = DBConnection.getConnection();
	        PreparedStatement stmt = conn.prepareStatement(sql)) {
	    	Usuario u = new Usuario(txtNombreR.getText(),txtContrasenyaR.getText());
	        stmt.setString(1, u.getNombre());
	        stmt.setString(2, u.getPassword());
	        stmt.setString(3, u.getCargo());
	        stmt.setDouble(4, u.getSalario());
	        

	        int filasInsertadas = stmt.executeUpdate();
	        txtNombreR.clear();
	        txtContrasenyaR.clear();
	        return filasInsertadas > 0;

	    } catch (SQLException e) {
	        e.printStackTrace();
	        return false;
	    }
	}
	@FXML
	public void goLogin(ActionEvent event) {
		try {
	        FXMLLoader loader = new FXMLLoader(getClass().getResource("/login.fxml"));
	        Scene scene = new Scene(loader.load());
	        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
	        stage.setScene(scene);
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	}
}
