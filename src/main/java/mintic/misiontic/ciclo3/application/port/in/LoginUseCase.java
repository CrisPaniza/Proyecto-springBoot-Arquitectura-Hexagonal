package mintic.misiontic.ciclo3.application.port.in;

import mintic.misiontic.ciclo3.application.service.dto.command.LoginCommand;
import mintic.misiontic.ciclo3.domain.model.UserModel;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public interface LoginUseCase {
  UserModel execute(@NotNull @Valid LoginCommand command);
}
