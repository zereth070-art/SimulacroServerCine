package es.daw.cinejdbc.repository;

import es.daw.cinejdbc.exception.AccesoDatosException;
import es.daw.cinejdbc.model.Director;
import es.daw.cinejdbc.model.Pelicula;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javax.sql.DataSource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class PeliculaRepositoryJdbc implements PeliculaRepository {

    private static final String SELECT_BASE = """
            SELECT p.id,
                   p.codigo,
                   p.titulo,
                   p.fecha_estreno,
                   p.entradas,
                   p.director_id,
                   d.id AS d_id,
                   d.nombre AS d_nombre
            FROM pelicula p
            JOIN director d ON d.id = p.director_id
            """;

    private final DataSource dataSource;

    @Override
    public Optional<Pelicula> findById(int id) {
        String sql = SELECT_BASE + " WHERE p.id = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al buscar la película por id", e);
        }
    }

    @Override
    public Optional<Pelicula> findByCodigo(String codigo) {
        String sql = SELECT_BASE + " WHERE p.codigo = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al buscar la película por código", e);
        }
    }

    @Override
    public List<Pelicula> findAll() {
        String sql = SELECT_BASE + " ORDER BY p.fecha_estreno DESC, p.titulo";
        List<Pelicula> peliculas = new ArrayList<>();
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                peliculas.add(mapRow(rs));
            }
            return peliculas;
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al listar las películas", e);
        }
    }

    @Override
    public Pelicula save(Pelicula pelicula) {
        String sql = """
                INSERT INTO pelicula (codigo, titulo, director_id, fecha_estreno, entradas)
                VALUES (?, ?, ?, ?, ?)
                """;
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, pelicula.getCodigo());
            ps.setString(2, pelicula.getTitulo());
            ps.setInt(3, pelicula.getDirector().getId());
            ps.setDate(4, Date.valueOf(pelicula.getFechaEstreno()));
            ps.setInt(5, pelicula.getEntradas());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    pelicula.setId(keys.getInt(1));
                }
            }
            return pelicula;
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al guardar la película", e);
        }
    }

    @Override
    public void update(Pelicula pelicula) {
        String sql = """
                UPDATE pelicula
                SET titulo = ?,
                    director_id = ?,
                    fecha_estreno = ?,
                    entradas = ?
                WHERE id = ?
                """;
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, pelicula.getTitulo());
            ps.setInt(2, pelicula.getDirector().getId());
            ps.setDate(3, Date.valueOf(pelicula.getFechaEstreno()));
            ps.setInt(4, pelicula.getEntradas());
            ps.setInt(5, pelicula.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al actualizar la película", e);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM pelicula WHERE id = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al borrar la película", e);
        }
    }

    @Override
    public long countByDirectorId(int directorId) {
        String sql = "SELECT COUNT(*) FROM pelicula WHERE director_id = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, directorId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
                return 0;
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al contar las películas del director", e);
        }
    }

    private Pelicula mapRow(ResultSet rs) throws SQLException {
        Director director = new Director(
                rs.getInt("d_id"),
                rs.getString("d_nombre")
        );
        Pelicula pelicula = new Pelicula();
        pelicula.setId(rs.getInt("id"));
        pelicula.setCodigo(rs.getString("codigo"));
        pelicula.setTitulo(rs.getString("titulo"));
        pelicula.setDirector(director);
        Date fechaEstreno = rs.getDate("fecha_estreno");
        pelicula.setEntradas(rs.getInt("entradas"));
        if (fechaEstreno != null) {
            pelicula.setFechaEstreno(fechaEstreno.toLocalDate());
        }
        return pelicula;
    }

    @Override
    public void vender(String codigo, int cantidad){
        String sql = """
            UPDATE pelicula SET entradas = entradas - ? WHERE codigo = ? AND entradas >= ?
        """;
        try (Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
           ps.setInt(1, cantidad);
           ps.setString(2, codigo);
           ps.setInt(3, cantidad);
           ps.executeUpdate();
        }catch (SQLException e){
            throw new AccesoDatosException.VentaNoRealizadoException(e.getMessage());
        }

    }
}
