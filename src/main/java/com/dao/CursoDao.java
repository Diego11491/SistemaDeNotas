package com.supermercado.dao;
import java.util.Optional;

public interface CursoDao {
  long crear(String codigo, String nombre);
  boolean existePorId(long id);
  boolean existePorCodigo(String codigo);
  Optional<Long> buscarIdPorCodigo(String codigo);
}
