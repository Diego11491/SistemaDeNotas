package com.example.GestionDeUsuarios;

import com.supermercado.dao.AlumnoDao;
import com.supermercado.dao.CursoDao;
import com.supermercado.dao.MatriculaDao;
import com.supermercado.exception.NegocioException;
import com.supermercado.service.NotaService;
import com.supermercado.service.impl.NotaServiceImpl;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class NotaServiceTest {

  @Test
  void matricular_ok() {
    AlumnoDao a = mock(AlumnoDao.class);
    CursoDao c = mock(CursoDao.class);
    MatriculaDao m = mock(MatriculaDao.class);

    when(a.existePorId(1L)).thenReturn(true);
    when(c.existePorId(2L)).thenReturn(true);
    when(m.existeMatricula(1L, 2L)).thenReturn(false);

    NotaService svc = new NotaServiceImpl(a, c, m);

    assertDoesNotThrow(() -> svc.matricular(1L, 2L));
    verify(m).matricular(1L, 2L);
  }

  @Test
  void asignar_nota_fuera_de_rango_falla() {
    NotaService svc = new NotaServiceImpl(mock(AlumnoDao.class), mock(CursoDao.class), mock(MatriculaDao.class));
    assertThrows(NegocioException.class, () -> svc.asignarNota(1L, 2L, 21.0));
    assertThrows(NegocioException.class, () -> svc.asignarNota(1L, 2L, -1.0));
  }

  @Test
  void reporte_por_alumno_ok() {
    AlumnoDao a = mock(AlumnoDao.class);
    CursoDao c = mock(CursoDao.class);
    MatriculaDao m = mock(MatriculaDao.class);

    when(a.existePorId(1L)).thenReturn(true);

    // === STUB CORRECTO: List<Object[]> ===
    List<Object[]> filas = new ArrayList<>();
    filas.add(new Object[]{ 2L, "PROG1", "Programación I", 18.0 });
    when(m.notasPorAlumno(1L)).thenReturn(filas);

    NotaService svc = new NotaServiceImpl(a, c, m);
    List<Map<String,Object>> res = svc.reporteNotasPorAlumno(1L);

    assertEquals(1, res.size());
    assertEquals("PROG1", res.get(0).get("codigo"));
    assertEquals(18.0, (Double) res.get(0).get("nota"));
  }

  @Test
  void reporte_por_curso_ok() {
    AlumnoDao a = mock(AlumnoDao.class);
    CursoDao c = mock(CursoDao.class);
    MatriculaDao m = mock(MatriculaDao.class);

    when(c.existePorId(7L)).thenReturn(true);

    // === STUB CORRECTO: List<Object[]> ===
    List<Object[]> filas = new ArrayList<>();
    filas.add(new Object[]{ 1L, "11223344", "Diego", 17.5 });
    filas.add(new Object[]{ 2L, "77889900", "Luis", 15.0 });
    when(m.notasPorCurso(7L)).thenReturn(filas);

    NotaService svc = new NotaServiceImpl(a, c, m);
    var out = svc.reporteNotasPorCurso(7L);

    assertEquals(2, out.size());
    assertEquals("11223344", out.get(0).get("dni"));
    assertEquals(17.5, (Double) out.get(0).get("nota"));
  }
}
