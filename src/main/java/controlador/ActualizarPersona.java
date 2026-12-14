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
		String id = request.getParameter("id");
		String cedula = request.getParameter("cedula");
		String nombre = request.getParameter("nombre");
		String apellido = request.getParameter("apellido");
		
		//Crear objeto persona
		Persona personaActualizar = new Persona(Integer.parseInt(id), cedula, nombre, apellido);
		
		//Hablo con el modelo para actualizar la persona o agregarla
		if (request.getParameter("action").equals("editar")) {
			Persona.update(personaActualizar);
		} else if (request.getParameter("action").equals("agregar")) {
			Persona.create(personaActualizar);
		}
		//Devolver los datos a la vista
		response.sendRedirect("listar");
		
		
	}

}
