package modelo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Persona implements Serializable {
	private static final long serialVersionUID = 1L;
	private Integer id;
	private String cedula;
	private String nombre;
	private String apellido;
	private static List<Persona> personas = null;
	
	public Persona() {
	}

	
	public Persona(Integer id, String cedula, String nombre, String apellido) {
		this.id = id;
		this.cedula = cedula;
		this.nombre = nombre;
		this.apellido = apellido;
	}
	
	public Integer getId() {
		return id;
	}



	public void setId(Integer id) {
		this.id = id;
	}



	public String getCedula() {
		return cedula;
	}

	public void setCedula(String cedula) {
		this.cedula = cedula;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	@Override
	public String toString() {
		return "Persona [id=" + id + ", cedula=" + cedula + ", nombre=" + nombre + ", apellido=" + apellido + "]";
	}
	
	//Operaciones CRUD sobre persona
	
	public static List<Persona> listar() {
		if (personas == null) {
			personas = new ArrayList<Persona>();
			personas.add(new Persona(1, "1755580432", "Juan", "Pérez"));
			personas.add(new Persona(2, "1854580473", "María", "González"));
			personas.add(new Persona(3, "0352540482", "Carlos", "Ramírez"));
			
		}
		return personas;
	}
	
	public static Persona getById(Integer id) {
		
		for (Persona persona : listar()) {
			if (persona.getId().equals(id)) {
				return persona;
			}
		}
		return null;
	}
	
	public static void update(Persona persona) {
		for (int i = 0; i < listar().size(); i++) {
			Persona actual = listar().get(i);
			if (actual.getId().equals(persona.getId())) {
				listar().set(i, persona);
				break;
			}
		}
	}
	
	public static void create(Persona persona) {
		listar().add(persona);
	}
	
	public static void delete(Integer id) {
		for (int i = 0; i < listar().size(); i++) {
			Persona actual = listar().get(i);
			if (actual.getId().equals(id)) {
				listar().remove(i);
				break;
			}
		}
	}
	
}
