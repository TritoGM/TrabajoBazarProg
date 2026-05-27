package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DBConnection {
	 private static final String URL      = "jdbc:mysql://localhost:3306/bazar";
	    private static final String USER     = "root";
	    private static final String PASSWORD = "1234";

	    public static Connection getConnection() throws SQLException {
	        return DriverManager.getConnection(URL, USER, PASSWORD);
	    }
	    public boolean verificarLogin(String nombre, String password) {
	        String sql = "SELECT * FROM usuarios WHERE nombre = ? AND password = ?";

	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement stmt = conn.prepareStatement(sql)) {

	            stmt.setString(1, nombre);
	            stmt.setString(2, password);

	            ResultSet rs = stmt.executeQuery();
	            if(rs.next()) {
	            	Usuario u = new Usuario();
	            	u.setId(rs.getInt("id"));
	            	u.setCargo(rs.getString("cargo"));
	            	
	            	UsuarioActual.setUser(u);
	            	return true;
	            }
	            return false;

	        } catch (SQLException e) {
	            e.printStackTrace();
	            return false;
	        }
	    }
	    
}
