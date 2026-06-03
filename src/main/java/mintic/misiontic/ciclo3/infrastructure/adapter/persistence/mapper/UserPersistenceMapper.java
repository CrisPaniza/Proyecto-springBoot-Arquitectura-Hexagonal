package mintic.misiontic.ciclo3.infrastructure.adapter.persistence.mapper;

import mintic.misiontic.ciclo3.domain.enums.UserRole;
import mintic.misiontic.ciclo3.domain.enums.UserStatus;
import mintic.misiontic.ciclo3.domain.model.UserModel;
import mintic.misiontic.ciclo3.domain.valueobject.UserEmail;
import mintic.misiontic.ciclo3.domain.valueobject.UserId;
import mintic.misiontic.ciclo3.domain.valueobject.UserName;
import mintic.misiontic.ciclo3.domain.valueobject.UserPassword;
import mintic.misiontic.ciclo3.infrastructure.adapter.persistence.dto.UserPersistenceDto;
import mintic.misiontic.ciclo3.infrastructure.adapter.persistence.entity.UserEntity;
import lombok.experimental.UtilityClass;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@UtilityClass
public class UserPersistenceMapper {

  public UserPersistenceDto fromModelToDto(final UserModel user) {
    return new UserPersistenceDto(
        user.getId().value(),
        user.getName().value(),
        user.getEmail().value(),
        user.getPassword().value(),
        user.getRole().name(),
        user.getStatus().name(),
        null,
        null);
  }

  public UserEntity fromResultSetToEntity(final ResultSet resultSet) throws SQLException {
    return new UserEntity(
        resultSet.getString("id"),
        resultSet.getString("name"),
        resultSet.getString("email"),
        resultSet.getString("password"),
        resultSet.getString("role"),
        resultSet.getString("status"),
        resultSet.getString("created_at"),
        resultSet.getString("updated_at"));
  }

  public UserModel fromEntityToModel(final UserEntity entity) {
    return new UserModel(
        new UserId(entity.id()),
        new UserName(entity.name()),
        new UserEmail(entity.email()),
        UserPassword.fromHash(entity.password()),
        UserRole.fromString(entity.role()),
        UserStatus.fromString(entity.status()));
  }

  public UserModel fromResultSetToModel(final ResultSet resultSet) throws SQLException {
    return fromEntityToModel(fromResultSetToEntity(resultSet));
  }

  public List<UserModel> fromResultSetToModelList(final ResultSet resultSet) throws SQLException {
    final List<UserModel> users = new ArrayList<>();
    while (resultSet.next()) {
      users.add(fromResultSetToModel(resultSet));
    }
    return users;
  }
}