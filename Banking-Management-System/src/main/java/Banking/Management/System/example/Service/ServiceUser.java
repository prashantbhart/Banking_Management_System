package Banking.Management.System.example.Service;

import Banking.Management.System.example.Dto.UserDto;
import Banking.Management.System.example.Entity.User;

import java.util.List;

public interface ServiceUser {

    UserDto saveUser(UserDto userDto);

    List<User> getAllUser();

    List<UserDto> getUsersByState(String state);

    User getUserById(Long id);

    User updateUser(Long id, User user);

    void deleteUser(Long id);
}
