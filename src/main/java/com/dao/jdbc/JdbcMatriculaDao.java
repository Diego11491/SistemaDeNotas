package com.supermercado.dao.jdbc;

import com.supermercado.dao.MatriculaDao;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class JdbcMatriculaDao implements MatriculaDao {
  private final JdbcTemplate jdbc;
  public JdbcMatriculaDao(JdbcTemplate jdbc){ this.jdbc = jdbc; }

  @Override
  public boolean existeMatricula(long alumnoId, long cursoId){
    Integer c = jdbc.query("SELECT 1 FROM matricula WHERE alumno_id=? AND curso_id=?",
      ps -> { ps.setLong(1, alumnoId); ps.setLong(2, cursoId); },
      rs -> rs.next()?1:null);
    return c != null;
  }

  @Override
  public void matricular(long alumnoId, long cursoId){
    jdbc.update("INSERT INTO matricula(alumno_id, curso_id) VALUES (?,?)",
      ps -> { ps.setLong(1, alumnoId); ps.setLong(2, cursoId); });
  }

  @Override
  public void actualizarNota(long alumnoId, long cursoId, Double nota){
    jdbc.update("UPDATE matricula SET nota=? WHERE alumno_id=? AND curso_id=?",
      ps -> {
        if (nota == null) ps.setNull(1, java.sql.Types.DECIMAL);
        else ps.setBigDecimal(1, java.math.BigDecimal.valueOf(nota));
        ps.setLong(2, alumnoId); ps.setLong(3, cursoId);
      });
  }

  @Override
  public List<Object[]> notasPorAlumno(long alumnoId){
    return jdbc.query("""
        SELECT c.id, c.codigo, c.nombre, m.nota
          FROM matricula m
          JOIN curso c ON c.id = m.curso_id
         WHERE m.alumno_id = ?
         ORDER BY c.nombre
      """,
      ps -> ps.setLong(1, alumnoId),
      (rs, i) -> new Object[]{ rs.getLong(1), rs.getString(2), rs.getString(3),
                               (rs.getObject(4) == null ? null : rs.getDouble(4)) });
  }

  @Override
  public List<Object[]> notasPorCurso(long cursoId){
    return jdbc.query("""
        SELECT a.id, a.dni, a.nombre, m.nota
          FROM matricula m
          JOIN alumno a ON a.id = m.alumno_id
         WHERE m.curso_id = ?
         ORDER BY a.nombre
      """,
      ps -> ps.setLong(1, cursoId),
      (rs, i) -> new Object[]{ rs.getLong(1), rs.getString(2), rs.getString(3),
                               (rs.getObject(4) == null ? null : rs.getDouble(4)) });
  }
}
