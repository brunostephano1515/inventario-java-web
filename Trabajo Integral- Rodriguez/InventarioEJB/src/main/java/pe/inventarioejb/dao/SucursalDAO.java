package pe.inventarioejb.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

import java.util.List;

import pe.inventarioejb.entity.Sucursal;

public class SucursalDAO {

	private EntityManagerFactory emf = Persistence.createEntityManagerFactory("InventarioPU");

	public void registrar(Sucursal sucursal) {
		EntityManager em = emf.createEntityManager();
		try {
			em.getTransaction().begin();
			em.persist(sucursal);
			em.getTransaction().commit();
		} finally {
			em.close();
		}
	}

	public List<Sucursal> buscarTodos() {
		EntityManager em = emf.createEntityManager();
		try {
			TypedQuery<Sucursal> query = em.createNamedQuery("Sucursal.buscarTodos", Sucursal.class);
			return query.getResultList();
		} finally {
			em.close();
		}
	}

	public List<Sucursal> buscarPorNombre(String nombre) {
		EntityManager em = emf.createEntityManager();
		try {
			TypedQuery<Sucursal> query = em.createNamedQuery("Sucursal.buscarPorNombre", Sucursal.class);
			query.setParameter("nombre", nombre);
			return query.getResultList();
		} finally {
			em.close();
		}
	}

	public Sucursal buscarPorId(Integer idSucursal) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.find(Sucursal.class, idSucursal);
		} finally {
			em.close();
		}
	}

	public void actualizar(Sucursal sucursal) {
		EntityManager em = emf.createEntityManager();
		try {
			em.getTransaction().begin();
			em.merge(sucursal);
			em.getTransaction().commit();
		} finally {
			em.close();
		}
	}

	public void eliminar(Integer idSucursal) {
		EntityManager em = emf.createEntityManager();
		try {
			em.getTransaction().begin();
			Sucursal sucursal = em.find(Sucursal.class, idSucursal);
			if (sucursal != null) {
				em.remove(sucursal);
			}
			em.getTransaction().commit();
		} finally {
			em.close();
		}
	}
}
