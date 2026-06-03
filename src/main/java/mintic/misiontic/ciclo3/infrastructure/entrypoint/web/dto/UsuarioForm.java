package mintic.misiontic.ciclo3.infrastructure.entrypoint.web.dto;

import lombok.Data;

/** DTO para el formulario web de usuarios (Thymeleaf). */
@Data
public class UsuarioForm {

  private String cedula;    // mapea al campo 'id' del dominio
  private String nombre;    // mapea al campo 'name' del dominio
  private String email;
  private String clave;     // password en texto plano (solo al crear/cambiar)
  private String rol;       // ADMIN / MEMBER / REVIEWER
  private String estado;    // ACTIVE / INACTIVE / PENDING / BLOCKED
}
