package com.tutorconnect.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="bookings")
public class Booking {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private User student;
 @ManyToOne(optional=false) private User tutor;
 @ManyToOne(optional=false) private Subject subject;
 @Column(nullable=false) private LocalDateTime startAt;
 @Column(nullable=false) private LocalDateTime endAt;
 @Enumerated(EnumType.STRING) private BookingStatus status=BookingStatus.PENDING;
 private String notes;
 protected Booking(){}
 public Booking(User student,User tutor,Subject subject,LocalDateTime startAt,LocalDateTime endAt,String notes){this.student=student;this.tutor=tutor;this.subject=subject;this.startAt=startAt;this.endAt=endAt;this.notes=notes;}
 public Long getId(){return id;} public User getStudent(){return student;} public User getTutor(){return tutor;} public Subject getSubject(){return subject;}
 public LocalDateTime getStartAt(){return startAt;} public LocalDateTime getEndAt(){return endAt;} public BookingStatus getStatus(){return status;} public void setStatus(BookingStatus v){status=v;} public String getNotes(){return notes;}
}
