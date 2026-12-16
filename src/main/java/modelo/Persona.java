package modelo;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Persona implements Serializable {
	private static final long serialVersionUID = 1L;
	private Integer id;
	private String cedula;
	private String nombre;
	private String apellido;
	
	public Persona() {
	}

	
	public Persona(Integer id, String cedula, String nombre, String apellido) {
		this.id = id;
		this.cedula = cedula;
		this.nombre = nombre;
		this.apellido = apellido;
	}
	
	//Se usa en create() persona ya que el id es autoincremental
	public Persona(String cedula, String nombre, String apellido) {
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
	
	//Obtener lista de personas
	public static List<Persona> listar() {
		List<Persona> personas = new ArrayList<>();
		String sql = "SELECT id, cedula, nombre, apellido FROM personas";
		try (Connection con = Conexion.getInstancia().getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				personas.add(new Persona(rs.getInt("id"), rs.getString("cedula"),
						rs.getString("nombre"), rs.getString("apellido")));
			}
		} catch (SQLException e) {
			throw new RuntimeException("Error al listar personas", e);
		}
		return personas;
	}
	
	
	//Obtener persona por id
	public static Persona getById(Integer id) {
		
		String sql = "SELECT id, cedula, nombre, apellido FROM personas WHERE id = ?";
		
		try (Connection con = Conexion.getInstancia().getConnection();
				PreparedStatement ps = con.prepareStatement(sql)){
			
			ps.setInt(1, id);
			
			try (ResultSet rs = ps.executeQuery()){
				if (rs.next()) {
					return new Persona(rs.getInt("id"), rs.getString("cedula"), rs.getString("nombre"), rs.getString("apellido"));
				}	
			}
			
		}catch (SQLException e) {
			throw new RuntimeException("Error al obtener persona por id", e);
		}
		return null;
	}
	
	//Creacion de Persona persona 
	public static void create(Persona persona) {
		listar().add(persona);
		String sql = "INSERT INTO personas (cedula, nombre, apellido) VALUES (?, ?, ?)";
		try (Connection con = Conexion.getInstancia().getConnection();
				PreparedStatement ps = con.prepareStatement(sql)){
				ps.setString(1, persona.getCedula());
				ps.setString(2, persona.getNombre());
				ps.setString(3, persona.getApellido());
				
				ps.executeUpdate();
	} catch (SQLException e) {
			throw new RuntimeException("Error al crear persona", e);
		}
	}
	
	
	// Actualizar persona en base de datos
	public static void update(Persona persona) {
		if (persona == null) {
			throw new IllegalArgumentException("La persona no puede ser null");
		}
		if (persona.getId() == null) {
			throw new IllegalArgumentException("El id de la persona es obligatorio para actualizar");
		}
		String sql = "UPDATE personas SET cedula = ?, nombre = ?, apellido = ? WHERE id = ?";
		try (Connection con = Conexion.getInstancia().getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, persona.getCedula());
			ps.setString(2, persona.getNombre());
			ps.setString(3, persona.getApellido());
			ps.setInt(4, persona.getId());

			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException("Error al actualizar persona", e);
		}
	}
	

	public static void delete(Integer id) {
		if (id == null) {
			throw new IllegalArgumentException("El id de la persona es obligatorio para eliminar");
		}
		String sql = "DELETE FROM personas WHERE id = ?";
		try (Connection con = Conexion.getInstancia().getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);

			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException("Error al eliminar persona", e);
		}
	}
	
}