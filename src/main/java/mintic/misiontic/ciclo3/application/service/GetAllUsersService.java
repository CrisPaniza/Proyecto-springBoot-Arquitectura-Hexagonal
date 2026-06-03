package mintic.misiontic.ciclo3.application.service;

import mintic.misiontic.ciclo3.application.port.in.GetAllUsersUseCase;
import mintic.misiontic.ciclo3.application.port.out.GetAllUsersPort;
import mintic.misiontic.ciclo3.domain.model.UserModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetAllUsersService implements GetAllUsersUseCase {

  private final GetAllUsersPort getAllUsersPort;

  @Override
  public List<UserModel> execute() {
    return getAllUsersPort.getAll();
  }
}
