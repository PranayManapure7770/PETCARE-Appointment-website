package in.softronix.controller;

import in.softronix.Entity.Booking;
import in.softronix.Entity.User;
import in.softronix.Repository.BookingRepository;
import in.softronix.Repository.UserRepository;
import in.softronix.bind.AppointmentForm;
import in.softronix.services.BookingServices;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Controller
public class PetController {

    @Autowired
    private BookingRepository bookingRepository;

    @GetMapping("/")
    public String home() {
        return "index"; // home.html or home.jsp
    }

    @GetMapping("/book")
    public String loadAppointmentForm(Model model) {
        AppointmentForm form = new AppointmentForm();
        model.addAttribute("appointment", form);

        // Load pet types into model for dropdown
        List<String> petTypes = Arrays.asList("Dog", "Cat", "Bird", "Other");
        model.addAttribute("petTypes", petTypes);

        return "book"; // book.html or book.jsp
    }

    @Autowired
    private BookingServices bookingService;

    @PostMapping("/saveAppointment")
    public String handleAppointmentSubmission(@ModelAttribute("appointment") AppointmentForm form, Model model) {
        Booking booking = new Booking();
        booking.setOwnerName(form.getOwnerName());
        booking.setEmail(form.getEmail());
        booking.setAddress(form.getAddress());
        booking.setPetName(form.getPetName());
        booking.setPhone(form.getPhone());
        booking.setPetType(form.getPetType());
        booking.setAppointmentDate(LocalDateTime.now());

        Booking saved = bookingService.saveBooking(booking);

        return "redirect:/confirmation/" + saved.getId();
    }


    @GetMapping("/confirmation/{id}")
    public String showConfirmationPage(@PathVariable Long id, Model model) {
        Optional<Booking> bookingOpt = bookingService.getBookingById(id);
        if (bookingOpt.isPresent()) {
            model.addAttribute("booking", bookingOpt.get());
            return "confirmation"; // confirmation.html
        } else {
            model.addAttribute("errorMsg", "Booking not found!");
            return "error"; // You can create a simple error.html page or handle error differently
        }
    
    }
    @GetMapping("/login")
    public String login() {
        return "login"; // loads login.html
    }
    @GetMapping("/logout")
    public String logout() {
        return "login"; // loads login.html
    }
    
    @GetMapping("/doctors")
    public String doctorsPage() {
        return "doctors"; 
       
    }
    
    @GetMapping("/services")
    public String servicesPage() {
        return "our-services";
    }

    @GetMapping("/gallery")
    public String galleryPage() {
        return "gallery";
    }

    
    @Autowired
    private UserRepository userRepository;

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String processRegistration(@ModelAttribute("user") User user, Model model) {
        if (userRepository.findByEmail(user.getEmail()) != null) {
            model.addAttribute("error", "Email already exists!");
            return "register";
        }
        userRepository.save(user);
        return "redirect:/login";
    }
    
    }
