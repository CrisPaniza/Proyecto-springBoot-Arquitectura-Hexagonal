package mintic.misiontic.ciclo3.application.service;

import mintic.misiontic.ciclo3.application.port.out.EmailSenderPort;
import mintic.misiontic.ciclo3.domain.exception.EmailSenderException;
import mintic.misiontic.ciclo3.domain.model.EmailDestinationModel;
import mintic.misiontic.ciclo3.domain.model.UserModel;
import java.util.Objects;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailNotificationService {

  private static final String SUBJECT_CREATED = "Tu cuenta ha sido creada — Gestion de Usuarios";
  private static final String SUBJECT_UPDATED  = "Tu cuenta ha sido actualizada — Gestion de Usuarios";
  private static final String LOG_SEND_FAILED  = "[EmailNotificationService] correo no enviado. Causa: {}";

  private final EmailSenderPort emailSenderPort;

  public void notifyUserCreated(final UserModel user, final String plainPassword,
                                final String activationUrl) {
    final String template = loadTemplate("user-created.html");
    final String body = renderTemplate(template, Map.of(
            "name",          user.getName().value(),
            "email",         user.getEmail().value(),
            "password",      plainPassword,
            "role",          user.getRole().name(),
            "activationUrl", activationUrl));
    sendOrLog(buildDestination(user, SUBJECT_CREATED, body));
  }

  public void notifyUserUpdated(final UserModel user) {
    final String template = loadTemplate("user-updated.html");
    final String body = renderTemplate(template, Map.of(
            "name",   user.getName().value(),
            "email",  user.getEmail().value(),
            "role",   user.getRole().name(),
            "status", user.getStatus().name()));
    sendOrLog(buildDestination(user, SUBJECT_UPDATED, body));
  }

  private static EmailDestinationModel buildDestination(
          final UserModel user, final String subject, final String body) {
    return new EmailDestinationModel(user.getEmail().value(), user.getName().value(), subject, body);
  }

  private String loadTemplate(final String templateName) {
    final String path = "/templates/" + templateName;
    try (InputStream is = openResourceStream(path)) {
      if (Objects.isNull(is)) {
        throw EmailSenderException.becauseSendFailed(
                new IllegalStateException("Template not found: " + path));
      }
      return new String(is.readAllBytes(), StandardCharsets.UTF_8);
    } catch (IOException e) {
      throw EmailSenderException.becauseSendFailed(e);
    }
  }

  InputStream openResourceStream(final String path) {
    return getClass().getResourceAsStream(path);
  }

  private String renderTemplate(String template, final Map<String, String> values) {
    for (final Map.Entry<String, String> entry : values.entrySet()) {
      template = template.replace("{{" + entry.getKey() + "}}", entry.getValue());
    }
    return template;
  }

  private void sendOrLog(final EmailDestinationModel destination) {
    try {
      emailSenderPort.send(destination);
    } catch (final EmailSenderException e) {
      log.warn(LOG_SEND_FAILED, e.getMessage(), e);
      throw e;
    }
  }
}