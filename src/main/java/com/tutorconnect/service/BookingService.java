package com.tutorconnect.service;
import com.tutorconnect.dto.Requests.BookingRequest;import com.tutorconnect.entity.*;import com.tutorconnect.repository.*;import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;import java.util.List;
@Service
public class BookingService {
 private final BookingRepository bookings;private final UserRepository users;private final SubjectRepository subjects;
 public BookingService(BookingRepository b,UserRepository u,SubjectRepository s){bookings=b;users=u;subjects=s;}
 @Transactional public Booking create(String email,BookingRequest r){
  User student=users.findByEmail(email).orElseThrow();User tutor=users.findById(r.tutorId()).orElseThrow(()->new IllegalArgumentException("Tutor not found"));
  if(tutor.getRole()!=Role.TUTOR)throw new IllegalArgumentException("Selected user is not a tutor");
  if(student.getRole()!=Role.STUDENT)throw new IllegalArgumentException("Only students can book sessions");
  if(!r.endAt().isAfter(r.startAt()))throw new IllegalArgumentException("End time must be after start time");
  if(r.startAt().isBefore(java.time.LocalDateTime.now()))throw new IllegalArgumentException("Booking must be in the future");
  if(bookings.existsByTutorIdAndStatusInAndStartAtLessThanAndEndAtGreaterThan(tutor.getId(),List.of(BookingStatus.PENDING,BookingStatus.CONFIRMED),r.endAt(),r.startAt()))throw new IllegalArgumentException("Tutor already has a booking during this time");
  Subject subject=subjects.findById(r.subjectId()).orElseThrow(()->new IllegalArgumentException("Subject not found"));
  return bookings.save(new Booking(student,tutor,subject,r.startAt(),r.endAt(),r.notes()));
 }
 public List<Booking> mine(String email){User u=users.findByEmail(email).orElseThrow();return bookings.findByStudentIdOrTutorId(u.getId(),u.getId());}
 @Transactional public Booking status(Long id,String email,String status){Booking b=bookings.findById(id).orElseThrow(()->new IllegalArgumentException("Booking not found"));User actor=users.findByEmail(email).orElseThrow();if(!b.getStudent().getId().equals(actor.getId())&&!b.getTutor().getId().equals(actor.getId()))throw new IllegalArgumentException("Not allowed");BookingStatus next=BookingStatus.valueOf(status.toUpperCase());if(next==BookingStatus.CONFIRMED&&actor.getRole()!=Role.TUTOR)throw new IllegalArgumentException("Only tutor can confirm");if(next==BookingStatus.COMPLETED&&actor.getRole()!=Role.TUTOR)throw new IllegalArgumentException("Only tutor can complete");if(next==BookingStatus.CANCELLED&&b.getStatus()==BookingStatus.COMPLETED)throw new IllegalArgumentException("Completed booking cannot be cancelled");b.setStatus(next);return b;}
}
