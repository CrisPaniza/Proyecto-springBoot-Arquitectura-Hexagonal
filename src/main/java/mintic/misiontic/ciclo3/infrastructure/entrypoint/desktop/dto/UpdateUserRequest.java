package mintic.misiontic.ciclo3.infrastructure.entrypoint.desktop.dto;

public record UpdateUserRequest(
    String id,
    String name,
    String email,
    String password,
    String role,
    String status) {}
