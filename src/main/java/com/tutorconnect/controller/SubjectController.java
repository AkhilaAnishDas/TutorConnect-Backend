package com.tutorconnect.controller;
import com.tutorconnect.dto.Requests.SubjectRequest;import com.tutorconnect.entity.Subject;import com.tutorconnect.repository.SubjectRepository;import jakarta.validation.Valid;import org.springframework.security.access.prepost.PreAuthorize;import org.springframework.web.bind.annotation.*;import java.util.List;
@RestController @RequestMapping("/api/subjects")
public class SubjectController {private final SubjectRepository repo;public SubjectController(SubjectRepository r){repo=r;}
 @GetMapping public List<Subject> all(){return repo.findAll();}
 @PostMapping @PreAuthorize("hasRole('ADMIN')") public Subject create(@Valid @RequestBody SubjectRequest r){return repo.save(new Subject(r.name(),r.description()));}
}
