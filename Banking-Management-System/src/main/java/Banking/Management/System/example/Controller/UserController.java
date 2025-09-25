package Banking.Management.System.example.Controller;

import Banking.Management.System.example.Dto.UserDto;
import Banking.Management.System.example.Entity.User;
import Banking.Management.System.example.Service.ServiceUser;
import lombok.Generated;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/user")
public class UserController {
   private final ServiceUser serviceUser;

   @GetMapping("getall")
    public List<User> getAllUser(){
     return serviceUser.getAllUser();
   }

   @PostMapping("post")
    public UserDto createUser(@RequestBody UserDto userDto){
       return serviceUser.saveUser(userDto);
   }

    @GetMapping("/state")
    public List<UserDto> getUsersByState(@RequestParam String state) {
        return serviceUser.getUsersByState(state);
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return serviceUser.getUserById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) {
        return serviceUser.updateUser(id, user);
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        serviceUser.deleteUser(id);
        return "User deleted with id " + id;
    }


}
