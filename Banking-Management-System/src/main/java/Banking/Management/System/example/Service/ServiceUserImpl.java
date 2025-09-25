package Banking.Management.System.example.Service;

import Banking.Management.System.example.Dto.UserDto;
import Banking.Management.System.example.Entity.Address;
import Banking.Management.System.example.Entity.User;
import Banking.Management.System.example.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ServiceUserImpl implements ServiceUser{

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    public UserDto saveUser(UserDto userDto) {
        User newUser = modelMapper.map(userDto, User.class);
        // Save to DB
//        Link each address back to the user
        if (newUser.getAddresses() != null) {
            newUser.getAddresses().forEach(address -> address.setUser(newUser));
        }
        User savedUser = userRepository.save(newUser);

        // Entity → DTO
        return modelMapper.map(savedUser, UserDto.class);
    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public List<UserDto> getUsersByState(String state) {
        List<User> users = userRepository.findUsersByState(state);
        return users.stream()
                .map(user -> modelMapper.map(user, UserDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id " + id));

    }

    @Override
    public User updateUser(Long id, User user) {
        User existingUser = getUserById(id);
        existingUser.setName(user.getName());
        existingUser.setNumber(user.getNumber());

        // Reset relationships
        if (user.getAddresses() != null) {
            user.getAddresses().forEach(address -> address.setUser(existingUser));
            existingUser.setAddresses(user.getAddresses());
        }
        if (user.getAccounts() != null) {
            user.getAccounts().forEach(account -> account.setUser(existingUser));
            existingUser.setAccounts(user.getAccounts());
        }

        return userRepository.save(existingUser);
    }

    @Override
    public void deleteUser(Long id) {
        User user = getUserById(id);
        userRepository.delete(user);
    }


}
