package com.tutorconnect.controller;
import com.tutorconnect.dto.Requests.ReviewRequest;import com.tutorconnect.entity.*;import com.tutorconnect.repository.*;import jakarta.validation.Valid;import org.springframework.security.core.Authentication;import org.springframework.web.bind.annotation.*;import java.util.List;
@RestController @RequestMapping("/api/reviews")
public class ReviewController {private final ReviewRepository reviews;private final BookingRepository bookings;private final UserRepository users;
 public ReviewController(ReviewRepository r,BookingRepository b,UserRepository u){reviews=r;bookings=b;users=u;}
 @PostMapping public Review create(@Valid @RequestBody ReviewRequest r,Authentication a){User student=users.findByEmail(a.getName()).orElseThrow();Booking b=bookings.findById(r.bookingId()).orElseThrow(()->new IllegalArgumentException("Booking not found"));if(!b.getStudent().getId().equals(student.getId())||b.getStatus()!=BookingStatus.COMPLETED)throw new IllegalArgumentException("Only a student can review their completed booking");return reviews.save(new Review(student,b.getTutor(),b,r.rating(),r.comment()));}
 @GetMapping("/tutor/{id}") public List<Review> byTutor(@PathVariable Long id){return reviews.findByTutorIdOrderByCreatedAtDesc(id);}
}
