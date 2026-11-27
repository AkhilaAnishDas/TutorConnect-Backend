package com.tutorconnect.controller;
import com.tutorconnect.dto.Requests.TutorProfileRequest;import com.tutorconnect.entity.*;import com.tutorconnect.repository.*;import jakarta.validation.Valid;import org.springframework.security.core.Authentication;import org.springframework.web.bind.annotation.*;import java.util.List;
@RestController @RequestMapping("/api/tutors")
public class TutorController {private final UserRepository users;private final TutorProfileRepository profiles;
 public TutorController(UserRepository u,TutorProfileRepository p){users=u;profiles=p;}
 @GetMapping public List<TutorProfile> all(){return profiles.findAll();}
 @GetMapping("/{id}") public TutorProfile one(@PathVariable Long id){return profiles.findById(id).orElseThrow(()->new IllegalArgumentException("Tutor profile not found"));}
 @PostMapping("/profile") public TutorProfile create(@Valid @RequestBody TutorProfileRequest r,Authentication a){User u=users.findByEmail(a.getName()).orElseThrow();if(u.getRole()!=Role.TUTOR)throw new IllegalArgumentException("Only tutors can create profiles");if(profiles.existsById(u.getId()))throw new IllegalArgumentException("Profile already exists");return profiles.save(new TutorProfile(u,r.bio(),r.qualification(),r.experienceYears(),r.hourlyRate(),r.mode()));}
 @PutMapping("/profile") public TutorProfile update(@Valid @RequestBody TutorProfileRequest r,Authentication a){User u=users.findByEmail(a.getName()).orElseThrow();if(u.getRole()!=Role.TUTOR)throw new IllegalArgumentException("Only tutors can update profiles");profiles.deleteById(u.getId());return profiles.save(new TutorProfile(u,r.bio(),r.qualification(),r.experienceYears(),r.hourlyRate(),r.mode()));}
}
