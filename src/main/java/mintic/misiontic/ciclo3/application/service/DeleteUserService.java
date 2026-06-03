package mintic.misiontic.ciclo3.application.service;

import mintic.misiontic.ciclo3.application.port.in.DeleteUserUseCase;
import mintic.misiontic.ciclo3.application.port.out.DeleteUserPort;
import mintic.misiontic.ciclo3.application.port.out.GetUserByIdPort;
import mintic.misiontic.ciclo3.application.service.dto.command.DeleteUserCommand;
import mintic.misiontic.ciclo3.application.service.mapper.UserApplicationMapper;
import mintic.misiontic.ciclo3.domain.exception.UserNotFoundException;
import mintic.misiontic.ciclo3.domain.valueobject.UserId;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class DeleteUserService implements DeleteUserUseCase {

  private final DeleteUserPort deleteUserPort;
  private final GetUserByIdPort getUserByIdPort;
  private final Validator validator;

  @Override
  public void execute(final DeleteUserCommand command) {
    validateCommand(command);

    final UserId userId = UserApplicationMapper.fromDeleteCommandToUserId(command);
    ensureUserExists(userId);
    deleteUserPort.delete(userId);
  }

  private void validateCommand(final DeleteUserCommand command) {
    final Set<ConstraintViolation<DeleteUserCommand>> violations = validator.validate(command);
    if (!violations.isEmpty()) {
      throw new ConstraintViolationException(violations);
    }
  }

  private void ensureUserExists(final UserId userId) {
    getUserByIdPort
        .getById(userId)
        .orElseThrow(() -> UserNotFoundException.becauseIdWasNotFound(userId.value()));
  }
}
