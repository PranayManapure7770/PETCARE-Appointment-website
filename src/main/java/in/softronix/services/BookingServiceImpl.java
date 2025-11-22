package in.softronix.services;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.softronix.Entity.Booking;
import in.softronix.Repository.BookingRepository;

import java.util.List;
import java.util.Optional;

@Service
public class BookingServiceImpl implements BookingServices {

    @Autowired
    private BookingRepository repository;

    @Override
    public Booking saveBooking(Booking booking) {
        return repository.save(booking);
    }

    @Override
    public List<Booking> getAllBookings() {
        return repository.findAll();
    }
    @Override
    public Optional<Booking> getBookingById(Long id) {
        return repository.findById(id);
    }

}
