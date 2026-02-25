package com.micesun.backend2.repository;

import com.micesun.backend2.entity.ProductoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<ProductoEntity, Long> {
    // No necesitamos escribir código aquí, JpaRepository ya tiene save(), findAll(), etc.
    //JpaRepository es una interfaz de Spring Data JPA que proporciona métodos CRUD básicos para la entidad ProductoEntity.
    // Al extender JpaRepository, ProductoRepository hereda estos métodos sin necesidad de implementarlos manualmente.

}