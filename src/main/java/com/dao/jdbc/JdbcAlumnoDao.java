package com.supermercado.dao.jdbc;

import com.supermercado.dao.AlumnoDao;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public class JdbcAlumnoDao implements AlumnoDao {
  private final JdbcTemplate jdbc;
  public JdbcAlumnoDao(JdbcTemplate jdbc){ this.jdbc = jdbc; }

  @Override
  public long crear(String dni, String nombre) {
    jdbc.update("INSERT INTO alumno(dni, nombre) VALUES (?,?)",
      ps -> { ps.setString(1, dni); ps.setString(2, nombre); });
    return jdbc.queryForObject("SELECT id FROM alumno WHERE dni=?",
      new Object[]{dni}, Long.class);
  }

  @Override public boolean existePorId(long id){
    Integer c = jdbc.query("SELECT 1 FROM alumno WHERE id=?",
      ps -> ps.setLong(1, id), rs -> rs.next()?1:null);
    return c != null;
  }

  @Override public boolean existePorDni(String dni){
    Integer c = jdbc.query("SELECT 1 FROM alumno WHERE dni=?",
      ps -> ps.setString(1, dni), rs -> rs.next()?1:null);
    return c != null;
  }

  @Override public Optional<Long> buscarIdPorDni(String dni){
    Long id = jdbc.query("SELECT id FROM alumno WHERE dni=?",
      ps -> ps.setString(1,dni), rs -> rs.next()? rs.getLong(1): null);
    return Optional.ofNullable(id);
  }
}
