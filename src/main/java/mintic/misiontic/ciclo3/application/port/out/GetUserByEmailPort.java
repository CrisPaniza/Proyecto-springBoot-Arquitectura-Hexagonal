package mintic.misiontic.ciclo3.application.port.out;

import mintic.misiontic.ciclo3.domain.model.UserModel;
import mintic.misiontic.ciclo3.domain.valueobject.UserEmail;
import java.util.Optional;

public interface GetUserByEmailPort {
  Optional<UserModel> getByEmail(UserEmail email);
}
