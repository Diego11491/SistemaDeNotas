package com.supermercado.service.impl;

import com.supermercado.dao.AlumnoDao;
import com.supermercado.dao.CursoDao;
import com.supermercado.dao.MatriculaDao;
import com.supermercado.exception.NegocioException;
import com.supermercado.service.NotaService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class NotaServiceImpl implements NotaService {
  private final AlumnoDao alumnoDao; private final CursoDao cursoDao; private final MatriculaDao matDao;
  public NotaServiceImpl(AlumnoDao a, CursoDao c, MatriculaDao m){ this.alumnoDao=a; this.cursoDao=c; this.matDao=m; }

  @Override @Transactional
  public void matricular(long alumnoId, long cursoId){
    if (!alumnoDao.existePorId(alumnoId)) throw new NegocioException("Alumno no existe.");
    if (!cursoDao.existePorId(cursoId))   throw new NegocioException("Curso no existe.");
    if (matDao.existeMatricula(alumnoId, cursoId)) throw new NegocioException("Ya está matriculado.");
    matDao.matricular(alumnoId, cursoId);
  }

  @Override @Transactional
  public void asignarNota(long alumnoId, long cursoId, Double nota){
    if (!alumnoDao.existePorId(alumnoId)) throw new NegocioException("Alumno no existe.");
    if (!cursoDao.existePorId(cursoId))   throw new NegocioException("Curso no existe.");
    if (!matDao.existeMatricula(alumnoId, cursoId)) throw new NegocioException("Alumno no está matriculado en el curso.");
    if (nota != null && (nota < 0.0 || nota > 20.0)) throw new NegocioException("La nota debe estar entre 0 y 20.");
    matDao.actualizarNota(alumnoId, cursoId, nota);
  }

  @Override
  public List<Map<String,Object>> reporteNotasPorAlumno(long alumnoId){
    if (!alumnoDao.existePorId(alumnoId)) throw new NegocioException("Alumno no existe.");
    var rows = matDao.notasPorAlumno(alumnoId);
    List<Map<String,Object>> out = new ArrayList<>();
    for (Object[] r : rows) {
      out.add(Map.of("cursoId", (Long)r[0], "codigo", (String)r[1], "curso",(String)r[2], "nota", r[3]));
    }
    return out;
  }

  @Override
  public List<Map<String,Object>> reporteNotasPorCurso(long cursoId){
    if (!cursoDao.existePorId(cursoId)) throw new NegocioException("Curso no existe.");
    var rows = matDao.notasPorCurso(cursoId);
    List<Map<String,Object>> out = new ArrayList<>();
    for (Object[] r : rows) {
      out.add(Map.of("alumnoId",(Long)r[0], "dni",(String)r[1], "alumno",(String)r[2], "nota", r[3]));
    }
    return out;
  }
}
