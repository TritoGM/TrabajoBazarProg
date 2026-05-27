package model;

public class UsuarioActual {
	private static Usuario user;

	public static Usuario getUser() {
		return user;
	}

	public static void setUser(Usuario user) {
		UsuarioActual.user = user;
	}
	
}
