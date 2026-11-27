package com.tutorconnect.repository;
import com.tutorconnect.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface BookingRepository extends JpaRepository<Booking,Long> { List<Booking> findByStudentIdOrTutorId(Long studentId,Long tutorId); boolean existsByTutorIdAndStatusInAndStartAtLessThanAndEndAtGreaterThan(Long tutorId, java.util.List<com.tutorconnect.entity.BookingStatus> statuses, java.time.LocalDateTime end, java.time.LocalDateTime start); }
