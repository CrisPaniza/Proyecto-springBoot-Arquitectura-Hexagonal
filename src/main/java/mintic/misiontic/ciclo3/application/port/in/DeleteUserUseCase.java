package mintic.misiontic.ciclo3.application.port.in;

import mintic.misiontic.ciclo3.application.service.dto.command.DeleteUserCommand;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public interface DeleteUserUseCase {
  void execute(@NotNull @Valid DeleteUserCommand command);
}
