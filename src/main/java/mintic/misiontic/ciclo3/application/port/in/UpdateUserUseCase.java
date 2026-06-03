package mintic.misiontic.ciclo3.application.port.in;

import mintic.misiontic.ciclo3.application.service.dto.command.UpdateUserCommand;
import mintic.misiontic.ciclo3.domain.model.UserModel;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public interface UpdateUserUseCase {
  UserModel execute(@NotNull @Valid UpdateUserCommand command);
}
