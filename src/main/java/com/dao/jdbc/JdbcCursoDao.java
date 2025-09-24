package com.supermercado.dao.jdbc;

import com.supermercado.dao.CursoDao;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public class JdbcCursoDao implements CursoDao {
  private final JdbcTemplate jdbc;
  public JdbcCursoDao(JdbcTemplate jdbc){ this.jdbc = jdbc; }

  @Override
  public long crear(String codigo, String nombre){
    jdbc.update("INSERT INTO curso(codigo, nombre) VALUES (?,?)",
      ps -> { ps.setString(1, codigo); ps.setString(2, nombre); });
    return jdbc.queryForObject("SELECT id FROM curso WHERE codigo=?",
      new Object[]{codigo}, Long.class);
  }

  @Override public boolean existePorId(long id){
    Integer c = jdbc.query("SELECT 1 FROM curso WHERE id=?",
      ps -> ps.setLong(1, id), rs -> rs.next()?1:null);
    return c != null;
  }

  @Override public boolean existePorCodigo(String codigo){
    Integer c = jdbc.query("SELECT 1 FROM curso WHERE codigo=?",
      ps -> ps.setString(1, codigo), rs -> rs.next()?1:null);
    return c != null;
  }

  @Override public Optional<Long> buscarIdPorCodigo(String codigo){
    Long id = jdbc.query("SELECT id FROM curso WHERE codigo=?",
      ps -> ps.setString(1,codigo), rs -> rs.next()? rs.getLong(1): null);
    return Optional.ofNullable(id);
  }
}
