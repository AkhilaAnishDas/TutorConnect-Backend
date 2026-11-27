package com.tutorconnect.entity;
import jakarta.persistence.*;
@Entity @Table(name="subjects")
public class Subject {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true) private String name;
 private String description;
 protected Subject(){}
 public Subject(String name,String description){this.name=name;this.description=description;}
 public Long getId(){return id;} public String getName(){return name;} public String getDescription(){return description;}
 public void setName(String v){name=v;} public void setDescription(String v){description=v;}
}
