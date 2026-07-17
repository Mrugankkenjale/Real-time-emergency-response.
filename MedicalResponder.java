package com.example.emergency.domain;
import jakarta.persistence.*;
import java.time.Instant;
@Entity
public class MedicalResponder {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @Column(nullable=false) private String name;
  @Column(nullable=false) private String specialization;
  @Column(nullable=false) private String phone;
  @Column(nullable=false) private double latitude;
  @Column(nullable=false) private double longitude;
  @Enumerated(EnumType.STRING) @Column(nullable=false) private ResponderStatus status;
  @Column(nullable=false) private Instant lastSeen;
  protected MedicalResponder() {}
  public MedicalResponder(String name,String specialization,String phone,double latitude,double longitude,ResponderStatus status){this.name=name;this.specialization=specialization;this.phone=phone;this.latitude=latitude;this.longitude=longitude;this.status=status;this.lastSeen=Instant.now();}
  public Long getId(){return id;} public String getName(){return name;} public String getSpecialization(){return specialization;} public String getPhone(){return phone;} public double getLatitude(){return latitude;} public double getLongitude(){return longitude;} public ResponderStatus getStatus(){return status;} public Instant getLastSeen(){return lastSeen;}
  public void updateLocation(double lat,double lon){latitude=lat;longitude=lon;lastSeen=Instant.now();}
  public void setStatus(ResponderStatus status){this.status=status;lastSeen=Instant.now();}
}
