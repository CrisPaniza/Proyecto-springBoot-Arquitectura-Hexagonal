package mintic.misiontic.ciclo3.infrastructure.entrypoint.rest.controller;

import mintic.misiontic.ciclo3.application.port.in.CreateUserUseCase;
import mintic.misiontic.ciclo3.application.port.in.DeleteUserUseCase;
import mintic.misiontic.ciclo3.application.port.in.GetAllUsersUseCase;
import mintic.misiontic.ciclo3.application.port.in.GetUserByIdUseCase;
import mintic.misiontic.ciclo3.application.port.in.UpdateUserUseCase;
import mintic.misiontic.ciclo3.application.service.dto.command.CreateUserCommand;
import mintic.misiontic.ciclo3.application.service.dto.command.DeleteUserCommand;
import mintic.misiontic.ciclo3.application.service.dto.command.UpdateUserCommand;
import mintic.misiontic.ciclo3.application.service.dto.query.GetUserByIdQuery;
import mintic.misiontic.ciclo3.domain.model.UserModel;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.rest.dto.request.CreateUserRestRequest;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.rest.dto.request.UpdateUserRestRequest;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.rest.dto.response.UserRestResponse;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.rest.mapper.UserRestMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserRestController implements UserRestControllerDocs {

  private final CreateUserUseCase createUserUseCase;
  private final UpdateUserUseCase updateUserUseCase;
  private final DeleteUserUseCase deleteUserUseCase;
  private final GetUserByIdUseCase getUserByIdUseCase;
  private final GetAllUsersUseCase getAllUsersUseCase;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public UserRestResponse create(@Valid @RequestBody final CreateUserRestRequest request) {
    final CreateUserCommand command = UserRestMapper.toCreateCommand(request);
    final UserModel user = createUserUseCase.execute(command);
    return UserRestMapper.toResponse(user);
  }

  @GetMapping
  public List<UserRestResponse> getAll() {
    return UserRestMapper.toResponseList(getAllUsersUseCase.execute());
  }

  @GetMapping("/{id}")
  public UserRestResponse getById(@PathVariable final String id) {
    final GetUserByIdQuery query = UserRestMapper.toGetByIdQuery(id);
    final UserModel user = getUserByIdUseCase.execute(query);
    return UserRestMapper.toResponse(user);
  }

  @PutMapping("/{id}")
  public UserRestResponse update(
      @PathVariable final String id,
      @Valid @RequestBody final UpdateUserRestRequest request) {
    final UpdateUserCommand command = UserRestMapper.toUpdateCommand(id, request);
    final UserModel user = updateUserUseCase.execute(command);
    return UserRestMapper.toResponse(user);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable final String id) {
    final DeleteUserCommand command = UserRestMapper.toDeleteCommand(id);
    deleteUserUseCase.execute(command);
  }
}

