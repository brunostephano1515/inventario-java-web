package pe.inventarioweb.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import pe.inventarioejb.businesslogic.CategoriaBL;
import pe.inventarioejb.businesslogic.ProductoBL;
import pe.inventarioejb.entity.Categoria;
import pe.inventarioejb.entity.Producto;

/**
 * Servlet controlador del registro de Productos.
 * Flujo: JSP -> Servlet -> BL -> DAO -> JPA -> SQL Server
 */
@WebServlet("/producto")
public class ProductoController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private ProductoBL productoBL = new ProductoBL();
	private CategoriaBL categoriaBL = new CategoriaBL();

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String opcion = request.getParameter("opcion");
		if (opcion == null) {
			opcion = "nuevo";
		}
		switch (opcion) {
			case "nuevo": {
				nuevo(request, response);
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
		}
	}

	private void nuevo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		List<Categoria> listaCategorias = categoriaBL.buscarTodos();
		request.setAttribute("listaCategorias", listaCategorias);
		RequestDispatcher dispatcher = getServletContext().getRequestDispatcher("/nuevoProducto.jsp");
		dispatcher.forward(request, response);
	}

	private void registrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String nombre = request.getParameter("nombre");
		BigDecimal precio = new BigDecimal(request.getParameter("precio"));
		Integer stock = Integer.parseInt(request.getParameter("stock"));
		Integer idCategoria = Integer.parseInt(request.getParameter("idCategoria"));

		Categoria categoria = new Categoria();
		categoria.setIdCategoria(idCategoria);

		Producto producto = new Producto();
		producto.setNombre(nombre);
		producto.setPrecio(precio);
		producto.setStock(stock);
		producto.setCategoria(categoria);

		productoBL.registrarProducto(producto);

		// Volvemos a cargar el combo de categorías para mostrar el formulario limpio
		List<Categoria> listaCategorias = categoriaBL.buscarTodos();
		request.setAttribute("listaCategorias", listaCategorias);
		request.setAttribute("mensaje", "Producto registrado correctamente.");
		RequestDispatcher dispatcher = getServletContext().getRequestDispatcher("/nuevoProducto.jsp");
		dispatcher.forward(request, response);
	}
}
