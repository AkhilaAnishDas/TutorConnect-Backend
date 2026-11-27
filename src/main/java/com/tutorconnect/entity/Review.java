package com.tutorconnect.entity;
import jakarta.persistence.*;
import java.time.Instant;
@Entity @Table(name="reviews", uniqueConstraints=@UniqueConstraint(columnNames={"student_id","tutor_id","booking_id"}))
public class Review {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private User student;
 @ManyToOne(optional=false) private User tutor;
 @OneToOne(optional=false) private Booking booking;
 @Column(nullable=false) private Integer rating;
 @Column(length=2000) private String comment;
 private Instant createdAt=Instant.now();
 protected Review(){}
 public Review(User s,User t,Booking b,Integer r,String c){student=s;tutor=t;booking=b;rating=r;comment=c;}
 public Long getId(){return id;} public User getStudent(){return student;} public User getTutor(){return tutor;} public Booking getBooking(){return booking;} public Integer getRating(){return rating;} public String getComment(){return comment;} public Instant getCreatedAt(){return createdAt;}
}
