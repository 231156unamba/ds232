package com.example.__2ds2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.__2ds2.model.Articulo;

@Repository
public interface ArticuloRepository extends JpaRepository<Articulo, Long> {
}
