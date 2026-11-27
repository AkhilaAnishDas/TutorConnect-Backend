package com.tutorconnect.repository;
import com.tutorconnect.entity.TutorProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface TutorProfileRepository extends JpaRepository<TutorProfile,Long> { List<TutorProfile> findByUserNameContainingIgnoreCase(String name); }
