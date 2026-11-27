package com.tutorconnect.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity @Table(name="tutor_profiles")
public class TutorProfile {
 @Id private Long id;
 @OneToOne(fetch=FetchType.EAGER) @MapsId @JoinColumn(name="user_id") private User user;
 @Column(length=2000) private String bio;
 private String qualification;
 private Integer experienceYears;
 private BigDecimal hourlyRate;
 private String mode="ONLINE";
 protected TutorProfile(){}
 public TutorProfile(User user,String bio,String qualification,Integer experienceYears,BigDecimal hourlyRate,String mode){this.user=user;this.bio=bio;this.qualification=qualification;this.experienceYears=experienceYears;this.hourlyRate=hourlyRate;this.mode=mode;}
 public Long getId(){return id;} public User getUser(){return user;} public String getBio(){return bio;} public String getQualification(){return qualification;}
 public Integer getExperienceYears(){return experienceYears;} public BigDecimal getHourlyRate(){return hourlyRate;} public String getMode(){return mode;}
}
