package in.softronix.services;


import java.util.List;
import java.util.Optional;

import in.softronix.Entity.Booking;

public interface BookingServices {
    Booking saveBooking(Booking booking);
    List<Booking> getAllBookings(); // optional
    Optional<Booking> getBookingById(Long id);

}
