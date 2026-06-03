package mintic.misiontic.ciclo3.infrastructure.entrypoint.rest.mapper;

import mintic.misiontic.ciclo3.application.service.dto.command.CreateUserCommand;
import mintic.misiontic.ciclo3.application.service.dto.command.DeleteUserCommand;
import mintic.misiontic.ciclo3.application.service.dto.command.UpdateUserCommand;
import mintic.misiontic.ciclo3.application.service.dto.query.GetUserByIdQuery;
import mintic.misiontic.ciclo3.domain.model.UserModel;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.rest.dto.request.CreateUserRestRequest;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.rest.dto.request.UpdateUserRestRequest;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.rest.dto.response.UserRestResponse;
import lombok.experimental.UtilityClass;

import java.util.List;

@UtilityClass
public class UserRestMapper {

  public CreateUserCommand toCreateCommand(final CreateUserRestRequest request) {
    return new CreateUserCommand(
        request.id(),
        request.name(),
        request.email(),
        request.password(),
        request.role());
  }

  public UpdateUserCommand toUpdateCommand(final String id, final UpdateUserRestRequest request) {
    return new UpdateUserCommand(
        id,
        request.name(),
        request.email(),
        request.password(),
        request.role(),
        request.status());
  }

  public GetUserByIdQuery toGetByIdQuery(final String id) {
    return new GetUserByIdQuery(id);
  }

  public DeleteUserCommand toDeleteCommand(final String id) {
    return new DeleteUserCommand(id);
  }

  public UserRestResponse toResponse(final UserModel user) {
    return new UserRestResponse(
        user.getId().value(),
        user.getName().value(),
        user.getEmail().value(),
        user.getRole().name(),
        user.getStatus().name());
  }

  public List<UserRestResponse> toResponseList(final List<UserModel> users) {
    return users.stream().map(UserRestMapper::toResponse).toList();
  }
}

