package com.tutorconnect.repository;
import com.tutorconnect.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface SubjectRepository extends JpaRepository<Subject,Long> {  }
