package mintic.misiontic.ciclo3.application.port.in;

import mintic.misiontic.ciclo3.domain.model.UserModel;
import java.util.List;

public interface GetAllUsersUseCase {
  List<UserModel> execute();
}
