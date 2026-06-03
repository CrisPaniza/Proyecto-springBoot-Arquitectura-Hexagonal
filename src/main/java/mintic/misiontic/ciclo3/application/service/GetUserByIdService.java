package mintic.misiontic.ciclo3.application.service;

import mintic.misiontic.ciclo3.application.port.in.GetUserByIdUseCase;
import mintic.misiontic.ciclo3.application.port.out.GetUserByIdPort;
import mintic.misiontic.ciclo3.application.service.dto.query.GetUserByIdQuery;
import mintic.misiontic.ciclo3.application.service.mapper.UserApplicationMapper;
import mintic.misiontic.ciclo3.domain.exception.UserNotFoundException;
import mintic.misiontic.ciclo3.domain.model.UserModel;
import mintic.misiontic.ciclo3.domain.valueobject.UserId;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class GetUserByIdService implements GetUserByIdUseCase {

  private final GetUserByIdPort getUserByIdPort;
  private final Validator validator;

  @Override
  public UserModel execute(final GetUserByIdQuery query) {
    validateQuery(query);

    final UserId userId = UserApplicationMapper.fromGetUserByIdQueryToUserId(query);
    return getUserByIdPort
        .getById(userId)
        .orElseThrow(() -> UserNotFoundException.becauseIdWasNotFound(userId.value()));
  }

  private void validateQuery(final GetUserByIdQuery query) {
    final Set<ConstraintViolation<GetUserByIdQuery>> violations = validator.validate(query);
    if (!violations.isEmpty()) {
      throw new ConstraintViolationException(violations);
    }
  }
}
