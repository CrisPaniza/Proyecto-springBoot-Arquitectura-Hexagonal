package mintic.misiontic.ciclo3.domain.model;

import mintic.misiontic.ciclo3.domain.enums.UserRole;
import mintic.misiontic.ciclo3.domain.enums.UserStatus;
import mintic.misiontic.ciclo3.domain.valueobject.UserEmail;
import mintic.misiontic.ciclo3.domain.valueobject.UserId;
import mintic.misiontic.ciclo3.domain.valueobject.UserName;
import mintic.misiontic.ciclo3.domain.valueobject.UserPassword;
import lombok.Value;

@Value
public class UserModel {

  UserId id;
  UserName name;
  UserEmail email;
  UserPassword password;
  UserRole role;
  UserStatus status;

  public static UserModel create(
      final UserId id,
      final UserName name,
      final UserEmail email,
      final UserPassword password,
      final UserRole role) {
    return new UserModel(id, name, email, password, role, UserStatus.PENDING);
  }

  public UserModel activate() {
    return new UserModel(id, name, email, password, role, UserStatus.ACTIVE);
  }

  public UserModel deactivate() {
    return new UserModel(id, name, email, password, role, UserStatus.INACTIVE);
  }
}
