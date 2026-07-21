package pe.inventarioejb.businesslogic;

import java.util.List;

import pe.inventarioejb.dao.CategoriaDAO;
import pe.inventarioejb.entity.Categoria;

public class CategoriaBL {

	private CategoriaDAO categoriaDAO = new CategoriaDAO();

	public List<Categoria> buscarTodos() {
		return categoriaDAO.buscarTodos();
	}
}
