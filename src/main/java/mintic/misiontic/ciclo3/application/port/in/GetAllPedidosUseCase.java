package mintic.misiontic.ciclo3.application.port.in;

import mintic.misiontic.ciclo3.domain.model.PedidoModel;
import java.util.List;

public interface GetAllPedidosUseCase {
  List<PedidoModel> execute();
}
