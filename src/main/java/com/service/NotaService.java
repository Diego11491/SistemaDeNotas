package com.supermercado.service;
import java.util.List;
import java.util.Map;

public interface NotaService {
  void matricular(long alumnoId, long cursoId);
  void asignarNota(long alumnoId, long cursoId, Double nota); // permite null para “quitar nota”
  List<Map<String,Object>> reporteNotasPorAlumno(long alumnoId);
  List<Map<String,Object>> reporteNotasPorCurso(long cursoId);
}
