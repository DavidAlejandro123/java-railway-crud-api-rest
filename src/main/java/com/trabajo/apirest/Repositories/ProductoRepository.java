package com.trabajo.apirest.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.trabajo.apirest.Entities.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long>{

}
