package pe.inventarioejb.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import pe.inventarioejb.entity.Producto;

public class ProductoDAO {

	private EntityManagerFactory emf = Persistence.createEntityManagerFactory("InventarioPU");

	public void registrar(Producto producto) {
		EntityManager em = emf.createEntityManager();
		try {
			em.getTransaction().begin();
			em.persist(producto);
			em.getTransaction().commit();
		} finally {
			em.close();
		}
	}
}
