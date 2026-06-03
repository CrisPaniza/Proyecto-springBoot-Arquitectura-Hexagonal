package mintic.misiontic.ciclo3.application.port.in;

import mintic.misiontic.ciclo3.application.service.dto.query.GetUserByIdQuery;
import mintic.misiontic.ciclo3.domain.model.UserModel;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public interface GetUserByIdUseCase {
  UserModel execute(@NotNull @Valid GetUserByIdQuery query);
}
