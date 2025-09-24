package com.supermercado.service.impl;

import com.supermercado.dao.CursoDao;
import com.supermercado.exception.NegocioException;
import com.supermercado.service.CursoService;
import org.springframework.stereotype.Service;

@Service
public class CursoServiceImpl implements CursoService {
  private final CursoDao cursoDao;
  public CursoServiceImpl(CursoDao cursoDao){ this.cursoDao = cursoDao; }

  @Override
  public long crearCurso(String codigo, String nombre){
    if (codigo==null || codigo.isBlank()) throw new NegocioException("Código es obligatorio.");
    if (nombre==null || nombre.isBlank()) throw new NegocioException("Nombre es obligatorio.");
    if (cursoDao.existePorCodigo(codigo)) throw new NegocioException("Código ya registrado.");
    return cursoDao.crear(codigo.trim(), nombre.trim());
  }
}
