package mintic.misiontic.ciclo3.infrastructure.entrypoint.desktop.cli.handler;

import mintic.misiontic.ciclo3.domain.exception.UserAlreadyExistsException;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.desktop.cli.io.ConsoleIO;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.desktop.cli.io.UserResponsePrinter;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.desktop.controller.UserController;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.desktop.dto.CreateUserRequest;
import mintic.misiontic.ciclo3.infrastructure.entrypoint.desktop.dto.UserResponse;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public final class CreateUserHandler implements OperationHandler {

  private final UserController userController;
  private final ConsoleIO console;
  private final UserResponsePrinter printer;

  @Override
  public void handle() {
    final String id       = console.readRequired("ID                              : ");
    final String name     = console.readRequired("Name                            : ");
    final String email    = console.readRequired("Email                           : ");
    final String password = console.readRequired("Password                        : ");
    final String role     = console.readRequired("Role (ADMIN / MEMBER / REVIEWER): ");

    try {
      final UserResponse created =
          userController.createUser(new CreateUserRequest(id, name, email, password, role));
      console.println("\n  User created successfully.");
      printer.print(created);
    } catch (final UserAlreadyExistsException exception) {
      console.println("  Error: " + exception.getMessage());
    }
  }
}