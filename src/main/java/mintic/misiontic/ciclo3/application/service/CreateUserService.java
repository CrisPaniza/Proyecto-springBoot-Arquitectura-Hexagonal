package mintic.misiontic.ciclo3.application.service;

import mintic.misiontic.ciclo3.application.port.in.CreateUserUseCase;
import mintic.misiontic.ciclo3.application.port.out.GetUserByEmailPort;
import mintic.misiontic.ciclo3.application.port.out.SaveUserPort;
import mintic.misiontic.ciclo3.application.service.dto.command.CreateUserCommand;
import mintic.misiontic.ciclo3.application.service.mapper.UserApplicationMapper;
import mintic.misiontic.ciclo3.domain.exception.UserAlreadyExistsException;
import mintic.misiontic.ciclo3.domain.model.UserModel;
import mintic.misiontic.ciclo3.domain.valueobject.UserEmail;
import mintic.misiontic.ciclo3.infrastructure.adapter.persistence.repository.ActivationTokenRepository;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.util.Set;

@Slf4j
@Service
@RequiredArgsConstructor
public class CreateUserService implements CreateUserUseCase {

  private final SaveUserPort              saveUserPort;
  private final GetUserByEmailPort        getUserByEmailPort;
  private final EmailNotificationService  emailNotificationService;
  private final ActivationTokenRepository activationTokenRepository;
  private final Validator                 validator;

  @Value("${app.base-url:http://localhost:8080}")
  private String baseUrl;

  @Override
  public UserModel execute(final CreateUserCommand command) {
    validateCommand(command);
    ensureEmailIsNotTaken(new UserEmail(command.email()));

    final UserModel savedUser = saveUserPort.save(
            UserApplicationMapper.fromCreateCommandToModel(command));

    final String token         = activationTokenRepository.createToken(savedUser.getId().value());
    final String activationUrl = baseUrl + "/activar?token=" + token;

    log.info("[CreateUserService] Token generado para {}: {}", savedUser.getEmail().value(), activationUrl);

    emailNotificationService.notifyUserCreated(savedUser, command.password(), activationUrl);
    return savedUser;
  }

  private void validateCommand(final CreateUserCommand command) {
    final Set<ConstraintViolation<CreateUserCommand>> violations = validator.validate(command);
    if (!violations.isEmpty()) throw new ConstraintViolationException(violations);
  }

  private void ensureEmailIsNotTaken(final UserEmail email) {
    getUserByEmailPort.getByEmail(email).ifPresent(ignored -> {
      throw UserAlreadyExistsException.becauseEmailAlreadyExists(email.value());
    });
  }
}