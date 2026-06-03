package mintic.misiontic.ciclo3.infrastructure.entrypoint.desktop.cli.handler;

import mintic.misiontic.ciclo3.domain.exception.InvalidCredentialsException;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.desktop.cli.io.ConsoleIO;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.desktop.cli.io.UserResponsePrinter;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.desktop.controller.UserController;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.desktop.dto.LoginRequest;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.desktop.dto.UserResponse;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public final class LoginHandler implements OperationHandler {

  private final UserController userController;
  private final ConsoleIO console;
  private final UserResponsePrinter printer;

  @Override
  public void handle() {
    final String email    = console.readRequired("Email   : ");
    final String password = console.readRequired("Password: ");
    try {
      final UserResponse user = userController.login(new LoginRequest(email, password));
      console.println("\n  Login successful. Welcome!");
      printer.print(user);
    } catch (final InvalidCredentialsException exception) {
      console.println("  Error: " + exception.getMessage());
    }
  }
}