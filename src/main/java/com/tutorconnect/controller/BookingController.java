package com.tutorconnect.controller;
import com.tutorconnect.dto.Requests.*;import com.tutorconnect.entity.Booking;import com.tutorconnect.service.BookingService;import jakarta.validation.Valid;import org.springframework.security.core.Authentication;import org.springframework.web.bind.annotation.*;import java.util.List;
@RestController @RequestMapping("/api/bookings")
public class BookingController {private final BookingService service;public BookingController(BookingService s){service=s;}
 @PostMapping public Booking create(@Valid @RequestBody BookingRequest r,Authentication a){return service.create(a.getName(),r);}
 @GetMapping("/my") public List<Booking> mine(Authentication a){return service.mine(a.getName());}
 @PatchMapping("/{id}/status") public Booking status(@PathVariable Long id,@RequestBody StatusRequest r,Authentication a){return service.status(id,a.getName(),r.status());}
 @PatchMapping("/{id}/cancel") public Booking cancel(@PathVariable Long id,Authentication a){return service.status(id,a.getName(),"CANCELLED");}
}
