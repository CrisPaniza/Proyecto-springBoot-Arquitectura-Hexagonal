package mintic.misiontic.ciclo3.application.port.out;

import mintic.misiontic.ciclo3.domain.model.EmailDestinationModel;

public interface EmailSenderPort {
  void send(EmailDestinationModel destination);
}
