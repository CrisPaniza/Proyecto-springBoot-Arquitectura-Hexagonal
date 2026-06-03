package mintic.misiontic.ciclo3.infrastructure.entrypoint.desktop.cli.handler;

import mintic.misiontic.ciclo3.domain.exception.UserNotFoundException;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.desktop.cli.io.ConsoleIO;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.desktop.cli.io.UserResponsePrinter;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.desktop.controller.UserController;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.desktop.dto.UserResponse;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public final class FindUserByIdHandler implements OperationHandler {

  private final UserController userController;
  private final ConsoleIO console;
  private final UserResponsePrinter printer;

  @Override
  public void handle() {
    final String id = console.readRequired("User ID: ");
    try {
      final UserResponse user = userController.findUserById(id);
      printer.print(user);
    } catch (final UserNotFoundException exception) {
      console.println("  Not found: " + exception.getMessage());
    }
  }
}