package mintic.misiontic.ciclo3.application.port.out;

import mintic.misiontic.ciclo3.domain.model.UserModel;

public interface SaveUserPort {
  UserModel save(UserModel user);
}
