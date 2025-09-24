package com.supermercado.controller;

import com.supermercado.service.CursoService;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController @RequestMapping("/cursos")
public class CursoController {
  private final CursoService cursoService;
  public CursoController(CursoService s){ this.cursoService = s; }

  @PostMapping
  public Map<String,Object> crear(@RequestParam String codigo, @RequestParam String nombre){
    long id = cursoService.crearCurso(codigo, nombre);
    return Map.of("mensaje","Curso creado", "id", id);
  }
}
