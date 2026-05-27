package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Tab;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import model.DBConnection;
import model.Producto;
import model.Usuario;
import model.UsuarioActual;

public class MainController {
	@FXML
	TableView<Producto> tablaProductos;
	@FXML
	TextField txtNombre;
	@FXML
	TextField txtCantidad;
	@FXML
	TextField precioUd;
	@FXML
	Label labelProd;
	@FXML
	ListView<Usuario> listaUsers;
	@FXML private TableColumn<Producto, Integer> colId;
	@FXML private TableColumn<Producto, String> colNombre;
	@FXML private TableColumn<Producto, Integer> colCantidad;
	@FXML private TableColumn<Producto, Double> colPrecio;
	
	@FXML private TextField nombreSelect;
	@FXML private TextField salarioSelect;
	@FXML private TextField cargoSelect;
	@FXML private TextField passwordSelect;
	
	@FXML Tab administracion;
	@FXML 
	public boolean añadirProducto() {
		String sql = "INSERT INTO productos (nombre,cantidad,precio_unidad) VALUES (?, ?, ?)";

	    try (Connection conn = DBConnection.getConnection();
	        PreparedStatement stmt = conn.prepareStatement(sql)) {
	    	
	        stmt.setString(1, txtNombre.getText());
	        stmt.setString(2, txtCantidad.getText());
	        stmt.setString(3, precioUd.getText());
	        

	        int filasInsertadas = stmt.executeUpdate();
	        txtNombre.clear();
	        txtCantidad.clear();
	        precioUd.clear();
	        if(filasInsertadas > 0) {
	        	labelProd.setText("PRODUCTO CREADO");
	        	initialize();
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	        return false;
	    }
		return true;
	}
	public void initialize() {
		colId.setCellValueFactory(new PropertyValueFactory<>("id"));
	    colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
	    colCantidad.setCellValueFactory(new PropertyValueFactory<>("cantidad"));
	    colPrecio.setCellValueFactory(new PropertyValueFactory<>("precioUnidad"));
	    
	    cargarProductos();
	    
	    if(UsuarioActual.getUser().getCargo().equalsIgnoreCase("Jefe") || UsuarioActual.getUser().getCargo().equalsIgnoreCase("Subjefe")) {
		    cargarUsuarios();
	
		    
		    listaUsers.getSelectionModel().selectedItemProperty().addListener(
		        (observable, anterior, seleccionado) -> {
		            if (seleccionado != null) {
		            	nombreSelect.setText(seleccionado.getNombre());
		                salarioSelect.setText(String.valueOf(seleccionado.getSalario()));
		                cargoSelect.setText(seleccionado.getCargo());
		                passwordSelect.setText(seleccionado.getPassword());
		            }
		        }
		    );
	    }else {
	    	administracion.setDisable(true);
	    }
	}
	private void cargarUsuarios() {
		ObservableList<Usuario> lista = FXCollections.observableArrayList();
	    String sql = "SELECT * FROM usuarios";

	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql);
	         ResultSet rs = ps.executeQuery()) {

	        while (rs.next()) {
	            Usuario u = new Usuario();
	            u.setId(rs.getInt("id"));
	            u.setNombre(rs.getString("nombre"));
	            u.setSalario(rs.getDouble("salario"));
	            u.setCargo(rs.getString("cargo"));
	            u.setPassword(rs.getString("password"));
	            System.out.println(u);
	            lista.add(u);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    listaUsers.setItems(lista);
		
	}
	private void cargarProductos() {
		 ObservableList<Producto> lista = FXCollections.observableArrayList();
		    String sql = "SELECT * FROM productos";

		    try (Connection conn = DBConnection.getConnection();
		         PreparedStatement ps = conn.prepareStatement(sql);
		         ResultSet rs = ps.executeQuery()) {

		        while (rs.next()) {
		            Producto p = new Producto();
		            p.setId(rs.getInt("id"));
		            p.setNombre(rs.getString("nombre"));
		            p.setCantidad(rs.getInt("cantidad"));
		            p.setPrecioUnidad(rs.getDouble("precio_unidad"));
		            lista.add(p);
		        }

		    } catch (SQLException e) {
		        e.printStackTrace();
		    }

		    tablaProductos.setItems(lista);
	}
	
	@FXML
	public void guardarCambios(ActionEvent event) {
	    Usuario seleccionado = listaUsers.getSelectionModel().getSelectedItem();


	    String sql = "UPDATE usuarios SET nombre=?, salario=?, cargo=?, password=? WHERE id=?";

	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setString(1, nombreSelect.getText());
	        ps.setDouble(2, Double.parseDouble(salarioSelect.getText()));
	        ps.setString(3, cargoSelect.getText());
	        ps.setString(4, passwordSelect.getText());
	        ps.setInt(5, seleccionado.getId());

	        ps.executeUpdate();
	        cargarUsuarios(); 

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
}
