package com.supermercado.service.impl;

import com.supermercado.dao.AlumnoDao;
import com.supermercado.exception.NegocioException;
import com.supermercado.service.AlumnoService;
import org.springframework.stereotype.Service;

@Service
public class AlumnoServiceImpl implements AlumnoService {
  private final AlumnoDao alumnoDao;
  public AlumnoServiceImpl(AlumnoDao alumnoDao){ this.alumnoDao = alumnoDao; }

  @Override
  public long crearAlumno(String dni, String nombre){
    if (dni==null || dni.isBlank()) throw new NegocioException("DNI es obligatorio.");
    if (nombre==null || nombre.isBlank()) throw new NegocioException("Nombre es obligatorio.");
    if (alumnoDao.existePorDni(dni)) throw new NegocioException("DNI ya registrado.");
    return alumnoDao.crear(dni.trim(), nombre.trim());
  }
}
