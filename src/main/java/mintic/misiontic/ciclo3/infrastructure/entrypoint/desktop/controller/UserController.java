package mintic.misiontic.ciclo3.infrastructure.entrypoint.desktop.controller;

import mintic.misiontic.ciclo3.application.port.in.CreateUserUseCase;
import mintic.misiontic.ciclo3.application.port.in.DeleteUserUseCase;
import mintic.misiontic.ciclo3.application.port.in.GetAllUsersUseCase;
import mintic.misiontic.ciclo3.application.port.in.GetUserByIdUseCase;
import mintic.misiontic.ciclo3.application.port.in.LoginUseCase;
import mintic.misiontic.ciclo3.application.port.in.UpdateUserUseCase;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.desktop.dto.CreateUserRequest;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.desktop.dto.LoginRequest;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.desktop.dto.UpdateUserRequest;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.desktop.dto.UserResponse;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.desktop.mapper.UserDesktopMapper;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public final class UserController {

  private final CreateUserUseCase createUserUseCase;
  private final UpdateUserUseCase updateUserUseCase;
  private final DeleteUserUseCase deleteUserUseCase;
  private final GetUserByIdUseCase getUserByIdUseCase;
  private final GetAllUsersUseCase getAllUsersUseCase;
  private final LoginUseCase loginUseCase;

  public List<UserResponse> listAllUsers() {
    final var users = getAllUsersUseCase.execute();
    return UserDesktopMapper.toResponseList(users);
  }

  public UserResponse findUserById(final String id) {
    final var query = UserDesktopMapper.toGetByIdQuery(id);
    final var user = getUserByIdUseCase.execute(query);
    return UserDesktopMapper.toResponse(user);
  }

  public UserResponse createUser(final CreateUserRequest request) {
    final var command = UserDesktopMapper.toCreateCommand(request);
    final var user = createUserUseCase.execute(command);
    return UserDesktopMapper.toResponse(user);
  }

  public UserResponse updateUser(final UpdateUserRequest request) {
    final var command = UserDesktopMapper.toUpdateCommand(request);
    final var user = updateUserUseCase.execute(command);
    return UserDesktopMapper.toResponse(user);
  }

  public void deleteUser(final String id) {
    final var command = UserDesktopMapper.toDeleteCommand(id);
    deleteUserUseCase.execute(command);
  }

  public UserResponse login(final LoginRequest request) {
    final var command = UserDesktopMapper.toLoginCommand(request);
    final var user = loginUseCase.execute(command);
    return UserDesktopMapper.toResponse(user);
  }
}
