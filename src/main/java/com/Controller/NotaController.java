package com.supermercado.controller;

import com.supermercado.service.NotaService;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController @RequestMapping("/notas")
public class NotaController {
  private final NotaService notaService;
  public NotaController(NotaService s){ this.notaService = s; }

  @PostMapping("/matricular")
  public Map<String,Object> matricular(@RequestParam long alumnoId, @RequestParam long cursoId){
    notaService.matricular(alumnoId, cursoId);
    return Map.of("mensaje","Matrícula registrada", "alumnoId", alumnoId, "cursoId", cursoId);
  }

  // PUT /notas?alumnoId=1&cursoId=2&nota=15.5  (nota puede omitirse para dejarla null)
  @PutMapping
  public Map<String,Object> asignarNota(@RequestParam long alumnoId,
                                        @RequestParam long cursoId,
                                        @RequestParam(required=false) Double nota){
    notaService.asignarNota(alumnoId, cursoId, nota);
    return Map.of("mensaje","Nota actualizada", "alumnoId", alumnoId, "cursoId", cursoId, "nota", nota);
  }

  @GetMapping("/alumno/{alumnoId}")
  public List<Map<String,Object>> notasAlumno(@PathVariable long alumnoId){
    return notaService.reporteNotasPorAlumno(alumnoId);
  }

  @GetMapping("/curso/{cursoId}")
  public List<Map<String,Object>> notasCurso(@PathVariable long cursoId){
    return notaService.reporteNotasPorCurso(cursoId);
  }
}
