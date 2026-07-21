package pe.inventarioejb.businesslogic;

import java.util.List;

import pe.inventarioejb.dao.SucursalDAO;
import pe.inventarioejb.entity.Sucursal;

public class SucursalBL {

	private SucursalDAO sucursalDAO = new SucursalDAO();

	public void registrarSucursal(Sucursal sucursal) {
		sucursalDAO.registrar(sucursal);
	}

	public List<Sucursal> buscarTodos() {
		return sucursalDAO.buscarTodos();
	}

	public List<Sucursal> buscarPorNombre(String nombre) {
		return sucursalDAO.buscarPorNombre(nombre);
	}

	public Sucursal buscarPorId(Integer idSucursal) {
		return sucursalDAO.buscarPorId(idSucursal);
	}

	public void actualizarSucursal(Sucursal sucursal) {
		sucursalDAO.actualizar(sucursal);
	}

	public void eliminarSucursal(Integer idSucursal) {
		sucursalDAO.eliminar(idSucursal);
	}
}
