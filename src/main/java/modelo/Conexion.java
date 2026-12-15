package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Singleton que centraliza los datos de conexion a MySQL
 * (los mismos definidos en docker-compose.yml).
 */
public class Conexion {
	private static final String URL = "jdbc:mysql://localhost:3306/gestion_usuarios"
			+ "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
	private static final String USER = "admin";
	private static final String PASSWORD = "1234";

	private static Conexion instancia;

	private Conexion() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			throw new IllegalStateException("Driver MySQL no encontrado", e);
		}
	}

	public static synchronized Conexion getInstancia() {
		if (instancia == null) {
			instancia = new Conexion();
		}
		return instancia;
	}

	public Connection getConnection() throws SQLException {
		return DriverManager.getConnection(URL, USER, PASSWORD);
	}
}
