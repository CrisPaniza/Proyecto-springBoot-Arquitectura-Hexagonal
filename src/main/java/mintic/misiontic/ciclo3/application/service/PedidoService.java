package mintic.misiontic.ciclo3.application.service;

import mintic.misiontic.ciclo3.application.port.in.GetAllPedidosUseCase;
import mintic.misiontic.ciclo3.application.port.in.GetPedidoByIdUseCase;
import mintic.misiontic.ciclo3.application.port.in.SavePedidoUseCase;
import mintic.misiontic.ciclo3.application.port.in.DeletePedidoUseCase;
import mintic.misiontic.ciclo3.application.port.out.PedidoRepositoryPort;
import mintic.misiontic.ciclo3.domain.model.PedidoModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoService implements GetAllPedidosUseCase, GetPedidoByIdUseCase,
    SavePedidoUseCase, DeletePedidoUseCase {

  private final PedidoRepositoryPort pedidoRepositoryPort;

  // GetAllPedidosUseCase
  @Override
  public List<PedidoModel> execute() {
    return pedidoRepositoryPort.findAll();
  }

  // GetPedidoByIdUseCase
  @Override
  public PedidoModel executeGetById(final Long id) {
    return pedidoRepositoryPort.findById(id)
        .orElseThrow(() -> new RuntimeException("Pedido no encontrado: " + id));
  }

  // SavePedidoUseCase
  @Override
  public PedidoModel executeSave(final PedidoModel pedido) {
    if (pedido.getId() == null) {
      return pedidoRepositoryPort.save(pedido);
    }
    return pedidoRepositoryPort.update(pedido);
  }

  // DeletePedidoUseCase
  @Override
  public void executeDelete(final Long id) {
    pedidoRepositoryPort.deleteById(id);
  }
}
