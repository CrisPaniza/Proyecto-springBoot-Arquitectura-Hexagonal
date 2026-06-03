package mintic.misiontic.ciclo3.infrastructure.entrypoint.desktop.dto;

public record UserResponse(
    String id,
    String name,
    String email,
    String role,
    String status) {}
