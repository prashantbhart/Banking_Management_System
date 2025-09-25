package Banking.Management.System.example.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
      private String city;
      private String district;
      private String state;
      private Long pincode;

    @ManyToOne
    @JoinColumn(name = "user_id")// Foreign key in Address table
    @JsonBackReference
    private User user;
}
