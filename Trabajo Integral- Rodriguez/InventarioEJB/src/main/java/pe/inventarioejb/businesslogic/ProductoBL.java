package pe.inventarioejb.businesslogic;

import pe.inventarioejb.dao.ProductoDAO;
import pe.inventarioejb.entity.Producto;

public class ProductoBL {

	private ProductoDAO productoDAO = new ProductoDAO();

	public void registrarProducto(Producto producto) {
		productoDAO.registrar(producto);
	}
}
