package mintic.misiontic.ciclo3.domain.model;

import mintic.misiontic.ciclo3.domain.enums.PedidoEstado;
import lombok.Value;
import java.time.LocalDate;

@Value
public class PedidoModel {

  Long id;
  LocalDate fecha;
  LocalDate fechaEnvio;
  LocalDate fechaEntrega;
  String cliente;
  String proveedor;
  Double valor;
  PedidoEstado estado;
  String pais;
  String departamento;
  String ciudad;
  String nomenclaturaVivienda;
  Double propina;

  /** Crea un pedido nuevo (sin ID — lo asigna la BD). */
  public static PedidoModel crear(
      LocalDate fecha,
      LocalDate fechaEnvio,
      LocalDate fechaEntrega,
      String cliente,
      String proveedor,
      Double valor,
      PedidoEstado estado,
      String pais,
      String departamento,
      String ciudad,
      String nomenclaturaVivienda,
      Double propina) {
    return new PedidoModel(
        null, fecha, fechaEnvio, fechaEntrega,
        cliente, proveedor, valor, estado,
        pais, departamento, ciudad, nomenclaturaVivienda, propina);
  }
}
