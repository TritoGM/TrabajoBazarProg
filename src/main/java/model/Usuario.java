package model;

public class Usuario {
	private String nombre;
	private String password;
	private Integer id;
	private String cargo;
	private Double salario;
	
	
	
	public Usuario() {
		super();
	}



	public Usuario(String nombre, String password) {
		super();
		this.nombre = nombre;
		this.password = password;
		this.cargo = "Empleado";
		this.salario = (double) 1500;
	}



	public String getNombre() {
		return nombre;
	}



	public void setNombre(String nombre) {
		this.nombre = nombre;
	}



	public String getPassword() {
		return password;
	}



	public void setPassword(String password) {
		this.password = password;
	}



	public Integer getId() {
		return id;
	}



	public void setId(Integer id) {
		this.id = id;
	}



	public String getCargo() {
		return cargo;
	}



	public void setCargo(String cargo) {
		this.cargo = cargo;
	}



	public Double getSalario() {
		return salario;
	}



	public void setSalario(Double salario) {
		this.salario = salario;
	}



	@Override
	public String toString() {
		return "Usuario [nombre=" + nombre + ", password=" + password + ", id=" + id + ", cargo=" + cargo + ", salario="
				+ salario + "]";
	}
	
	
	
}
