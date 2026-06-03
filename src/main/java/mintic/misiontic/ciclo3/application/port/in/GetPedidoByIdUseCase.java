package mintic.misiontic.ciclo3.application.port.in;

import mintic.misiontic.ciclo3.domain.model.PedidoModel;

public interface GetPedidoByIdUseCase {
  PedidoModel executeGetById(Long id);
}
