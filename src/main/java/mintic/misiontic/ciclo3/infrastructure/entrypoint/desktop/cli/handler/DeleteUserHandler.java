package mintic.misiontic.ciclo3.infrastructure.entrypoint.desktop.cli.handler;

import mintic.misiontic.ciclo3.domain.exception.UserNotFoundException;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.desktop.cli.io.ConsoleIO;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.desktop.controller.UserController;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public final class DeleteUserHandler implements OperationHandler {

  private final UserController userController;
  private final ConsoleIO console;

  @Override
  public void handle() {
    final String id = console.readRequired("User ID to delete: ");
    try {
      userController.deleteUser(id);
      console.println("  User deleted successfully.");
    } catch (final UserNotFoundException exception) {
      console.println("  Not found: " + exception.getMessage());
    }
  }
}