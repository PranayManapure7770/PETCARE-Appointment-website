package in.softronix.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.softronix.Entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}