package pe.inventarioejb.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

import java.util.List;

import pe.inventarioejb.entity.Categoria;

public class CategoriaDAO {

	private EntityManagerFactory emf = Persistence.createEntityManagerFactory("InventarioPU");

	public List<Categoria> buscarTodos() {
		EntityManager em = emf.createEntityManager();
		try {
			TypedQuery<Categoria> query = em.createNamedQuery("Categoria.buscarTodos", Categoria.class);
			return query.getResultList();
		} finally {
			em.close();
		}
	}
}
