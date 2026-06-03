package mintic.misiontic.ciclo3.domain.enums;

public enum PedidoEstado {
  Pendiente,
  Enviado,
  Entregado,
  Cancelado;

  public static PedidoEstado fromString(final String value) {
    for (final PedidoEstado estado : values()) {
      if (estado.name().equalsIgnoreCase(value)) {
        return estado;
      }
    }
    throw new IllegalArgumentException("Estado de pedido no válido: " + value);
  }
}
