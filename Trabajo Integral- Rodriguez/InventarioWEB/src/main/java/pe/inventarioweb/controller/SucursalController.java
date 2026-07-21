package pe.inventarioweb.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

import com.google.gson.Gson;

import pe.inventarioejb.businesslogic.SucursalBL;
import pe.inventarioejb.entity.Sucursal;

/**
 * Servlet controlador del mantenimiento de Sucursales.
 * Flujo: JSP/AJAX -> Servlet -> BL -> DAO -> JPA -> SQL Server
 */
@WebServlet("/sucursal")
public class SucursalController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private SucursalBL sucursalBL = new SucursalBL();

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String opcion = request.getParameter("opcion");
		if (opcion == null) {
			opcion = "listar";
		}
		switch (opcion) {
			case "buscarPorNombre": {
				buscarPorNombre(request, response);
				break;
			}
			case "editar": {
				editar(request, response);
				break;
			}
			case "eliminar": {
				eliminar(request, response);
				break;
			}
			case "nuevo": {
				nuevo(request, response);
				break;
			}
			default: {
				listar(request, response);
				break;
			}
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String opcion = request.getParameter("opcion");
		switch (opcion) {
			case "registrar": {
				registrar(request, response);
				break;
			}
			case "actualizar": {
				actualizar(request, response);
				break;
			}
		}
	}

	// Se usa desde AJAX (fetch) para llenar la tabla sin recargar la página
	private void buscarPorNombre(HttpServletRequest request, HttpServletResponse response) throws IOException {
		String nombre = request.getParameter("nombre");
		if (nombre == null) {
			nombre = "";
		}
		List<Sucursal> listaSucursales = sucursalBL.buscarPorNombre(nombre);
		Gson gson = new Gson();
		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");
		response.getWriter().print(gson.toJson(listaSucursales));
	}

	private void listar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		RequestDispatcher dispatcher = getServletContext().getRequestDispatcher("/gestionSucursales.jsp");
		dispatcher.forward(request, response);
	}

	private void nuevo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		RequestDispatcher dispatcher = getServletContext().getRequestDispatcher("/nuevaSucursal.jsp");
		dispatcher.forward(request, response);
	}

	private void editar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Integer idSucursal = Integer.parseInt(request.getParameter("id"));
		Sucursal sucursal = sucursalBL.buscarPorId(idSucursal);
		request.setAttribute("sucursal", sucursal);
		RequestDispatcher dispatcher = getServletContext().getRequestDispatcher("/actualizarSucursal.jsp");
		dispatcher.forward(request, response);
	}

	private void eliminar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Integer idSucursal = Integer.parseInt(request.getParameter("id"));
		sucursalBL.eliminarSucursal(idSucursal);
		RequestDispatcher dispatcher = getServletContext().getRequestDispatcher("/gestionSucursales.jsp");
		dispatcher.forward(request, response);
	}

	private void registrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String nombre = request.getParameter("nombre");
		String direccion = request.getParameter("direccion");
		String telefono = request.getParameter("telefono");
		String estado = request.getParameter("estado");

		Sucursal sucursal = new Sucursal();
		sucursal.setNombre(nombre);
		sucursal.setDireccion(direccion);
		sucursal.setTelefono(telefono);
		sucursal.setEstado(estado);

		sucursalBL.registrarSucursal(sucursal);

		RequestDispatcher dispatcher = getServletContext().getRequestDispatcher("/gestionSucursales.jsp");
		dispatcher.forward(request, response);
	}

	private void actualizar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Integer idSucursal = Integer.parseInt(request.getParameter("idSucursal"));
		String nombre = request.getParameter("nombre");
		String direccion = request.getParameter("direccion");
		String telefono = request.getParameter("telefono");
		String estado = request.getParameter("estado");

		Sucursal sucursal = new Sucursal();
		sucursal.setIdSucursal(idSucursal);
		sucursal.setNombre(nombre);
		sucursal.setDireccion(direccion);
		sucursal.setTelefono(telefono);
		sucursal.setEstado(estado);

		sucursalBL.actualizarSucursal(sucursal);

		RequestDispatcher dispatcher = getServletContext().getRequestDispatcher("/gestionSucursales.jsp");
		dispatcher.forward(request, response);
	}
}
