package mintic.misiontic.ciclo3.application.port.out;

import mintic.misiontic.ciclo3.domain.model.UserModel;
import java.util.List;

public interface GetAllUsersPort {
  List<UserModel> getAll();
}
