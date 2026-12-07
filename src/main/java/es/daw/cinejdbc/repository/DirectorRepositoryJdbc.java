package es.daw.cinejdbc.repository;

import es.daw.cinejdbc.dto.EstadisticaDirectorDto;
import es.daw.cinejdbc.exception.AccesoDatosException;
import es.daw.cinejdbc.model.Director;
import java.sql.Connection;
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
public class DirectorRepositoryJdbc implements DirectorRepository {

    private final DataSource dataSource;

    @Override
    public List<Director> findAll() {
        String sql = "SELECT id, nombre FROM director ORDER BY nombre";
        List<Director> directores = new ArrayList<>();
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                directores.add(mapRow(rs));
            }
            return directores;
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al listar los directores", e);
        }
    }

    @Override
    public Optional<Director> findById(int id) {
        String sql = "SELECT id, nombre FROM director WHERE id = ?";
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
            throw new AccesoDatosException("Error al buscar el director por id", e);
        }
    }

    @Override
    public Director save(Director director) {
        String sql = "INSERT INTO director (nombre) VALUES (?)";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, director.getNombre());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    director.setId(keys.getInt(1));
                }
            }
            return director;
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al guardar el director", e);
        }
    }

    @Override
    public void update(Director director) {
        String sql = "UPDATE director SET nombre = ? WHERE nombre = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, director.getNombre());
            ps.setString(2, String.valueOf(director.getId()));
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al actualizar el director", e);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM director WHERE id = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al borrar el director", e);
        }
    }

    @Override
    public List<EstadisticaDirectorDto> listarEstadisticas(String nombre) {
        List<EstadisticaDirectorDto> estadisticas = new ArrayList<>();
        String sql = """
            SELECT d.nombre,
                       COUNT(p.id) AS num_peliculas,
                       COALESCE(SUM(p.entradas), 0) AS total_entradas
                FROM director d
                LEFT JOIN pelicula p ON p.director_id = d.id
                GROUP BY d.id, d.nombre
                ORDER BY d.nombre
                """;

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)){
            ResultSet  rs = ps.executeQuery(sql);
            while (rs.next()) {
                String nombreDirector = rs.getString("nombre");
                long numbrePelicula = rs.getLong("num_peliculas");
                long totalEntradas = rs.getLong("total_entradas");
                EstadisticaDirectorDto estadisticaDirectorDto = new EstadisticaDirectorDto(nombreDirector, numbrePelicula, totalEntradas);
                estadisticas.add(estadisticaDirectorDto);
            }
            return estadisticas;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private Director mapRow(ResultSet rs) throws SQLException {
        return new Director(
                rs.getInt("id"),
                rs.getString("nombre")
        );
    }

}

