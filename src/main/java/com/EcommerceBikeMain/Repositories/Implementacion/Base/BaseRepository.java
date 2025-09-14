package com.EcommerceBikeMain.Repositories.Implementacion.Base;

import java.util.List;
import java.util.Optional;

import com.EcommerceBikeMain.Repositories.Interfaces.Base.IBaseRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

/**
 * Clase base para la implementación de repositorios.
 * Esta clase puede contener métodos comunes para todos los repositorios.
 * Cada repositorio específico puede extender esta clase para heredar su
 * funcionalidad.
 */
public class BaseRepository<T, ID> implements IBaseRepository<T, ID> {
	@PersistenceContext
	private EntityManager entityManager;

	private Class<T> entityClass;

	public BaseRepository(Class<T> entityClass) {
		this.entityClass = entityClass;
	}

	/**
	 * Funcion base para crear una entidad
	 * 
	 * @author Eliot
	 * @param entity
	 * @since 2025-09-13
	 * @return entidad creada
	 */
	@Override
	public T crear(T entity) {
		try {
			entityManager.persist(entity);
			return entity;
		} catch (Exception e) {
			throw new RuntimeException("Error al guardar el dato BaseRepository.Crear()", e.getCause());
		}
	}

	/**
	 * Funcion base para actualizar una entidad
	 * 
	 * @author Eliot
	 * @param entity
	 * @since 2025-09-13
	 * @return entidad actualizada
	 */
	@Override
	public T actualizar(T entity) {
		try {
			return entityManager.merge(entity);
		} catch (Exception e) {
			throw new RuntimeException("Error al actualizar el dato BaseRepository.Actualizar()", e.getCause());
		}
	}

	/**
	 * Funcion base para obtener una entidad por su ID
	 * 
	 * @author Eliot
	 * @param entity
	 * @since 2025-09-13
	 * @return entidad o null
	 */
	@Override
	public Optional<T> obtenerPorId(ID id) {
		try {
			return Optional.ofNullable(entityManager.find(entityClass, id));
		} catch (Exception e) {
			throw new RuntimeException("Error al obtener el dato por ID BaseRepository.ObtenerPorId()", e.getCause());
		}
	}

	/**
	 * Funcion base para obtener todas las entidades que esten disponibles
	 * 
	 * @author Eliot
	 * @param entity
	 * @since 2025-09-13
	 * @return Lista de entidades
	 */
	@Override
	@SuppressWarnings("unchecked")
	public List<T> obtenerTodos() {
		try {
			String jpql = "SELECT e FROM " + entityClass.getSimpleName() + " e WHERE e.estado = true";
			return entityManager.createQuery(jpql).getResultList();
		} catch (Exception e) {
			throw new RuntimeException("Error al obtener todos los datos BaseRepository.ObtenerTodos()", e.getCause());
		}
	}

	/**
	 * Funcion base para borrar una entidad (logico)
	 * 
	 * @author Eliot
	 * @param entity
	 * @since 2025-09-13
	 */
	@Override
	public void eliminar(T entity) {
		// Se hara un sofdelete actualizando el campo Estado de cada entiedad
		try {
			entity.getClass().getMethod("SetEstado", Boolean.class).invoke(entity, false);

			entityManager.merge(entity);

		} catch (Exception e) {
			throw new RuntimeException("Error al borrar el dato, o ya fue borrado anteriormente", e);
		}
	}

}
