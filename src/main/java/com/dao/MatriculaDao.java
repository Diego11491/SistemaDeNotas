package com.supermercado.dao;
import java.util.List;

public interface MatriculaDao {
  boolean existeMatricula(long alumnoId, long cursoId);
  void matricular(long alumnoId, long cursoId);
  void actualizarNota(long alumnoId, long cursoId, Double nota); // admite null para “sin nota”
  // Reportes
  List<Object[]> notasPorAlumno(long alumnoId); // [cursoId, codigo, nombre, nota]
  List<Object[]> notasPorCurso(long cursoId);   // [alumnoId, dni, nombre, nota]
}
