package mintic.misiontic.ciclo3.application.port.out;

import mintic.misiontic.ciclo3.domain.valueobject.UserId;

public interface DeleteUserPort {
  void delete(UserId userId);
}
