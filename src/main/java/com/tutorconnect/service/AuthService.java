package com.tutorconnect.service;
import com.tutorconnect.dto.AuthDtos.*;import com.tutorconnect.entity.*;import com.tutorconnect.repository.UserRepository;import com.tutorconnect.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;
@Service
public class AuthService {
 private final UserRepository users;private final PasswordEncoder encoder;private final JwtService jwt;
 public AuthService(UserRepository u,PasswordEncoder e,JwtService j){users=u;encoder=e;jwt=j;}
 @Transactional public AuthResponse register(RegisterRequest r){
  if(users.existsByEmail(r.email().toLowerCase()))throw new IllegalArgumentException("Email is already registered");
  Role role;try{role=r.role()==null?Role.STUDENT:Role.valueOf(r.role().toUpperCase());}catch(Exception e){throw new IllegalArgumentException("Role must be STUDENT or TUTOR");}
  if(role==Role.ADMIN)throw new IllegalArgumentException("Admin accounts cannot be self-registered");
  User u=users.save(new User(r.name(),r.email().toLowerCase(),encoder.encode(r.password()),role));return response(u);
 }
 public AuthResponse login(LoginRequest r){User u=users.findByEmail(r.email().toLowerCase()).orElseThrow(()->new IllegalArgumentException("Invalid email or password"));if(!encoder.matches(r.password(),u.getPassword()))throw new IllegalArgumentException("Invalid email or password");return response(u);}
 private AuthResponse response(User u){return new AuthResponse(jwt.generate(u.getEmail(),u.getRole().name()),u.getId(),u.getName(),u.getEmail(),u.getRole().name());}
}
