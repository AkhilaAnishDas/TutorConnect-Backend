package com.tutorconnect.repository;
import com.tutorconnect.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface ReviewRepository extends JpaRepository<Review,Long> { List<Review> findByTutorIdOrderByCreatedAtDesc(Long tutorId); }
