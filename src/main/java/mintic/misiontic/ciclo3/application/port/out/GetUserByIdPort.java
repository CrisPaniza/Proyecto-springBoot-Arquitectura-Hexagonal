package mintic.misiontic.ciclo3.application.port.out;

import mintic.misiontic.ciclo3.domain.model.UserModel;
import mintic.misiontic.ciclo3.domain.valueobject.UserId;
import java.util.Optional;

public interface GetUserByIdPort {
  Optional<UserModel> getById(UserId userId);
}
