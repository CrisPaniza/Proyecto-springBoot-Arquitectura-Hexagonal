package mintic.misiontic.ciclo3.infrastructure.adapter.persistence.repository;

import mintic.misiontic.ciclo3.application.port.out.PedidoRepositoryPort;
import mintic.misiontic.ciclo3.domain.enums.PedidoEstado;
import mintic.misiontic.ciclo3.domain.model.PedidoModel;
import mintic.misiontic.ciclo3.infrastructure.adapter.persistence.exception.PersistenceException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Slf4j
@Repository
@RequiredArgsConstructor
public class PedidoRepositoryMySQL implements PedidoRepositoryPort {

  private final DataSource dataSource;

  private static final String SQL_FIND_ALL =
      "SELECT id, fecha, fecha_envio, fecha_entrega, cliente, proveedor, valor, estado, "
      + "pais, departamento, ciudad, nomenclatura_vivienda, propina "
      + "FROM pedidos ORDER BY fecha DESC";

  private static final String SQL_FIND_BY_ID =
      "SELECT id, fecha, fecha_envio, fecha_entrega, cliente, proveedor, valor, estado, "
      + "pais, departamento, ciudad, nomenclatura_vivienda, propina "
      + "FROM pedidos WHERE id = ? LIMIT 1";

  private static final String SQL_INSERT =
      "INSERT INTO pedidos (fecha, fecha_envio, fecha_entrega, cliente, proveedor, valor, estado, "
      + "pais, departamento, ciudad, nomenclatura_vivienda, propina) "
      + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

  private static final String SQL_UPDATE =
      "UPDATE pedidos SET fecha=?, fecha_envio=?, fecha_entrega=?, cliente=?, proveedor=?, "
      + "valor=?, estado=?, pais=?, departamento=?, ciudad=?, nomenclatura_vivienda=?, propina=?, "
      + "updated_at=NOW() WHERE id=?";

  private static final String SQL_DELETE = "DELETE FROM pedidos WHERE id=?";

  @Override
  public List<PedidoModel> findAll() {
    try (Connection conn = dataSource.getConnection();
         PreparedStatement ps = conn.prepareStatement(SQL_FIND_ALL);
         ResultSet rs = ps.executeQuery()) {
      List<PedidoModel> list = new ArrayList<>();
      while (rs.next()) list.add(fromResultSet(rs));
      return list;
    } catch (SQLException e) {
      throw new RuntimeException("Error listando pedidos", e);
    }
  }

  @Override
  public Optional<PedidoModel> findById(final Long id) {
    try (Connection conn = dataSource.getConnection();
         PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_ID)) {
      ps.setLong(1, id);
      try (ResultSet rs = ps.executeQuery()) {
        return rs.next() ? Optional.of(fromResultSet(rs)) : Optional.empty();
      }
    } catch (SQLException e) {
      throw new RuntimeException("Error buscando pedido id=" + id, e);
    }
  }

  @Override
  public PedidoModel save(final PedidoModel p) {
    try (Connection conn = dataSource.getConnection();
         PreparedStatement ps = conn.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {
      bindParams(ps, p, false);
      ps.executeUpdate();
      try (ResultSet keys = ps.getGeneratedKeys()) {
        if (keys.next()) {
          return findById(keys.getLong(1)).orElseThrow();
        }
      }
    } catch (SQLException e) {
      throw new RuntimeException("Error guardando pedido", e);
    }
    throw new RuntimeException("No se pudo obtener el ID generado del pedido");
  }

  @Override
  public PedidoModel update(final PedidoModel p) {
    try (Connection conn = dataSource.getConnection();
         PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {
      bindParams(ps, p, true);
      ps.executeUpdate();
      return findById(p.getId()).orElseThrow();
    } catch (SQLException e) {
      throw new RuntimeException("Error actualizando pedido id=" + p.getId(), e);
    }
  }

  @Override
  public void deleteById(final Long id) {
    try (Connection conn = dataSource.getConnection();
         PreparedStatement ps = conn.prepareStatement(SQL_DELETE)) {
      ps.setLong(1, id);
      ps.executeUpdate();
    } catch (SQLException e) {
      throw new RuntimeException("Error eliminando pedido id=" + id, e);
    }
  }

  // ── helpers ─────────────────────────────────────────────────────────────────

  private static PedidoModel fromResultSet(final ResultSet rs) throws SQLException {
    Date fechaEnvioDate    = rs.getDate("fecha_envio");
    Date fechaEntregaDate  = rs.getDate("fecha_entrega");
    double propina = rs.getDouble("propina");
    Double propinaVal = rs.wasNull() ? null : propina;

    return new PedidoModel(
        rs.getLong("id"),
        rs.getDate("fecha").toLocalDate(),
        fechaEnvioDate   != null ? fechaEnvioDate.toLocalDate()   : null,
        fechaEntregaDate != null ? fechaEntregaDate.toLocalDate() : null,
        rs.getString("cliente"),
        rs.getString("proveedor"),
        rs.getDouble("valor"),
        PedidoEstado.fromString(rs.getString("estado")),
        rs.getString("pais"),
        rs.getString("departamento"),
        rs.getString("ciudad"),
        rs.getString("nomenclatura_vivienda"),
        propinaVal);
  }

  /** Si forUpdate=true, el último parámetro es el id (para el WHERE). */
  private static void bindParams(
      final PreparedStatement ps, final PedidoModel p, final boolean forUpdate)
      throws SQLException {
    ps.setDate(1, Date.valueOf(p.getFecha()));
    if (p.getFechaEnvio() != null)   ps.setDate(2, Date.valueOf(p.getFechaEnvio()));
    else                             ps.setNull(2, Types.DATE);
    if (p.getFechaEntrega() != null) ps.setDate(3, Date.valueOf(p.getFechaEntrega()));
    else                             ps.setNull(3, Types.DATE);
    ps.setString(4, p.getCliente());
    ps.setString(5, p.getProveedor());
    ps.setDouble(6, p.getValor());
    ps.setString(7, p.getEstado().name());
    ps.setString(8, p.getPais());
    ps.setString(9, p.getDepartamento());
    ps.setString(10, p.getCiudad());
    ps.setString(11, p.getNomenclaturaVivienda());
    if (p.getPropina() != null) ps.setDouble(12, p.getPropina());
    else                        ps.setNull(12, Types.DECIMAL);
    if (forUpdate) ps.setLong(13, p.getId());
  }
}
