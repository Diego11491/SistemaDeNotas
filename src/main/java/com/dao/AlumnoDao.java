package com.supermercado.dao;
import java.util.Optional;

public interface AlumnoDao {
  long crear(String dni, String nombre);
  boolean existePorId(long id);
  boolean existePorDni(String dni);
  Optional<Long> buscarIdPorDni(String dni);
}
