package com.supermercado.controller;

import com.supermercado.service.AlumnoService;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController @RequestMapping("/alumnos")
public class AlumnoController {
  private final AlumnoService alumnoService;
  public AlumnoController(AlumnoService s){ this.alumnoService = s; }

  @PostMapping
  public Map<String,Object> crear(@RequestParam String dni, @RequestParam String nombre){
    long id = alumnoService.crearAlumno(dni, nombre);
    return Map.of("mensaje","Alumno creado", "id", id);
  }
}
