package controlador;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.Persona;


@WebServlet("/listar")
public class GestionUsuarios extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public GestionUsuarios() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		// 1 Obtengo parametros si envia
		
		
		// 2 Hablo con el modelo para otbener datos si necesita
			 List<Persona> personas = Persona.listar();
			 
			 request.setAttribute("personas", personas);
			 request.getRequestDispatcher("listar.jsp").forward(request, response);
		
		// 3 Envio los datos a la vista
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// Lógica para manejar solicitudes POST
	}

}
