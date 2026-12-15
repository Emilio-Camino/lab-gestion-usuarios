package controlador;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.Persona;

import java.io.IOException;


@WebServlet("/ActualizarPersona")
public class ActualizarPersona extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public ActualizarPersona() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//1. Obtengo parametros si los envia
		String action = request.getParameter("action");
		String idParam = request.getParameter("id");
		Integer id = (idParam != null && !idParam.isEmpty()) ? Integer.parseInt(idParam) : null;
		
		//Consulto al modelo para obtener datos si es necesario
		switch(action) {
		case "agregar":
			request.getRequestDispatcher("agregar.jsp").forward(request, response);
			break;
		case "editar":
			Persona persona = Persona.getById(id);
			request.setAttribute("persona", persona);
			request.getRequestDispatcher("actualizar.jsp").forward(request, response);
			break;
		case "eliminar":
			Persona.delete(id);
			break;
		}
		
		// 3 Envio los datos a la vista
			 response.sendRedirect("listar");
		
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//Obtener
		String idParam = request.getParameter("id");
		String action = request.getParameter("action");
		String cedula = request.getParameter("cedula");
		String nombre = request.getParameter("nombre");
		String apellido = request.getParameter("apellido");
		
		//Crear objeto persona
		// Hablo con el modelo para actualizar la persona o agregarla
		if ("editar".equals(action)) {
			Integer id = (idParam != null && !idParam.isBlank()) ? Integer.valueOf(idParam) : null;
			Persona personaActualizar = new Persona(id, cedula, nombre, apellido);
			Persona.update(personaActualizar);
		} else if ("agregar".equals(action)) {
			Persona personaActualizar = new Persona(cedula, nombre, apellido);
			Persona.create(personaActualizar);
		}
		//Devolver los datos a la vista
		response.sendRedirect("listar");
		
		
	}

}
