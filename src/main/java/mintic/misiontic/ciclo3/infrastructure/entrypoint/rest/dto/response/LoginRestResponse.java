package mintic.misiontic.ciclo3.infrastructure.entrypoint.rest.dto.response;

public record LoginRestResponse(
        String token,
        String tipo,
        String email,
        String nombre,
        String rol) {
}