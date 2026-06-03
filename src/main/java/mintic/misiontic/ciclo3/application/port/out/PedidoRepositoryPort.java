package mintic.misiontic.ciclo3.application.port.out;

import mintic.misiontic.ciclo3.domain.model.PedidoModel;
import java.util.List;
import java.util.Optional;

public interface PedidoRepositoryPort {
  List<PedidoModel> findAll();
  Optional<PedidoModel> findById(Long id);
  PedidoModel save(PedidoModel pedido);
  PedidoModel update(PedidoModel pedido);
  void deleteById(Long id);
}
