package Banking.Management.System.example.Repository;

import Banking.Management.System.example.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    @Query("SELECT DISTINCT u FROM User u JOIN u.addresses a WHERE a.state = :state")
    List<User> findUsersByState(@Param("state") String state);


}
