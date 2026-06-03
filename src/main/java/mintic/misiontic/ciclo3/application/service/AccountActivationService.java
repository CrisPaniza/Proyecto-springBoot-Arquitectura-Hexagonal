package mintic.misiontic.ciclo3.application.service;

import mintic.misiontic.ciclo3.application.port.in.UpdateUserUseCase;
import mintic.misiontic.ciclo3.application.port.out.GetUserByIdPort;
import mintic.misiontic.ciclo3.application.service.dto.command.UpdateUserCommand;
import mintic.misiontic.ciclo3.domain.model.UserModel;
import mintic.misiontic.ciclo3.domain.valueobject.UserId;
import mintic.misiontic.ciclo3.infrastructure.adapter.persistence.repository.ActivationTokenRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class AccountActivationService {

    private final ActivationTokenRepository tokenRepository;
    private final GetUserByIdPort           getUserByIdPort;
    private final UpdateUserUseCase         updateUserUseCase;

    public String generateActivationToken(final String userId) {
        return tokenRepository.createToken(userId);
    }

    public boolean activateAccount(final String token) {
        final Optional<String> userIdOpt = tokenRepository.findValidUserId(token);
        if (userIdOpt.isEmpty()) {
            log.warn("[AccountActivationService] Token inválido o expirado: {}", token);
            return false;
        }
        final String userId = userIdOpt.get();
        final UserModel user = getUserByIdPort.getById(new UserId(userId)).orElse(null);
        if (user == null) {
            log.warn("[AccountActivationService] Usuario no encontrado para userId={}", userId);
            return false;
        }
        try {
            updateUserUseCase.execute(new UpdateUserCommand(
                    user.getId().value(),
                    user.getName().value(),
                    user.getEmail().value(),
                    null,
                    user.getRole().name(),
                    "ACTIVE"));
            tokenRepository.markAsUsed(token);
            log.info("[AccountActivationService] Cuenta activada para userId={}", userId);
            return true;
        } catch (Exception e) {
            log.error("[AccountActivationService] Error activando cuenta: {}", e.getMessage(), e);
            return false;
        }
    }
}