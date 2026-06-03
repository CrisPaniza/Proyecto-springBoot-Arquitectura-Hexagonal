package mintic.misiontic.ciclo3.application.port.out;

import mintic.misiontic.ciclo3.domain.model.UserModel;

public interface UpdateUserPort {
  UserModel update(UserModel user);
}
