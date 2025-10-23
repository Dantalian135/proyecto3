package pe.edu.uni.demospring.model;

import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
public class Usuario {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id; // Clave primaria autogenerada

	private String nombre;

	@Column(unique = true, nullable = false) // Asegura que el email sea único y obligatorio
	private String email;

	private String password;

	// Constructor vacío (Obligatorio para JPA)
	public Usuario() {
	}

	// Constructor con parámetros
	public Usuario(String nombre, String email, String password) {
		this.nombre = nombre;
		this.email = email;
		this.password = password;
	}

	// Getters y Setters
	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
}
