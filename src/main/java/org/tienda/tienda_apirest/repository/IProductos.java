package org.tienda.tienda_apirest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.tienda.tienda_apirest.domain.Productos;

import java.util.List;
import java.util.Optional;

@Repository
public interface IProductos extends JpaRepository<Productos, Long> {

    List<Productos> findByNombreContainingIgnoreCase(String nombre);

}
