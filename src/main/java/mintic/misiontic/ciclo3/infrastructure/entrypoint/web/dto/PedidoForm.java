package mintic.misiontic.ciclo3.infrastructure.entrypoint.web.dto;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

/** DTO para el formulario web de pedidos (Thymeleaf). */
@Data
public class PedidoForm {

  private Long id;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate fecha;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate fechaEnvio;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate fechaEntrega;

  private String cliente;
  private String proveedor;
  private Double valor;
  private String estado;
  private String pais;
  private String departamento;
  private String ciudad;
  private String nomenclaturaVivienda;
  private Double propina;
}
