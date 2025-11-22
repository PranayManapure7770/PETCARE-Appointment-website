package in.softronix.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ownerName;
    private String email;

    private String phone;
    
    @Column(length = 500)
    private String address;

    private String petName;
    private String petType;

    private LocalDateTime appointmentDate;
}
