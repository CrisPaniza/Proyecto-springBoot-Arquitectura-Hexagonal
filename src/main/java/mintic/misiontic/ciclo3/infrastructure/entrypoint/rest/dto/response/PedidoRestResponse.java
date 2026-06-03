package mintic.misiontic.ciclo3.infrastructure.entrypoint.rest.dto.response;

import java.time.LocalDate;

public record PedidoRestResponse(
        Long id,
        LocalDate fecha,
        LocalDate fechaEnvio,
        LocalDate fechaEntrega,
        String cliente,
        String proveedor,
        Double valor,
        String estado,
        String pais,
        String departamento,
        String ciudad,
        String nomenclaturaVivienda,
        Double propina) {
}