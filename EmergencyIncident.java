package com.example.emergency.domain;
import jakarta.persistence.*;
import java.time.Instant;
@Entity
public class EmergencyIncident {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @Column(nullable=false) private String title;
  @Column(nullable=false,length=1000) private String description;
  @Column(nullable=false) private double latitude;
  @Column(nullable=false) private double longitude;
  @Enumerated(EnumType.STRING) @Column(nullable=false) private Severity severity;
  @Enumerated(EnumType.STRING) @Column(nullable=false) private IncidentStatus status;
  private Long assignedResponderId;
  private Double responderDistanceKm;
  private Integer estimatedArrivalMinutes;
  @Column(nullable=false,updatable=false) private Instant createdAt;
  private Instant resolvedAt;
  protected EmergencyIncident() {}
  public EmergencyIncident(String title,String description,double latitude,double longitude,Severity severity){this.title=title;this.description=description;this.latitude=latitude;this.longitude=longitude;this.severity=severity;this.status=IncidentStatus.OPEN;this.createdAt=Instant.now();}
  public Long getId(){return id;} public String getTitle(){return title;} public String getDescription(){return description;} public double getLatitude(){return latitude;} public double getLongitude(){return longitude;} public Severity getSeverity(){return severity;} public IncidentStatus getStatus(){return status;} public Long getAssignedResponderId(){return assignedResponderId;} public Double getResponderDistanceKm(){return responderDistanceKm;} public Integer getEstimatedArrivalMinutes(){return estimatedArrivalMinutes;} public Instant getCreatedAt(){return createdAt;} public Instant getResolvedAt(){return resolvedAt;}
  public void assign(Long responderId,double distance,int eta){assignedResponderId=responderId;responderDistanceKm=distance;estimatedArrivalMinutes=eta;status=IncidentStatus.ASSIGNED;}
  public void setStatus(IncidentStatus value){status=value;if(value==IncidentStatus.RESOLVED)resolvedAt=Instant.now();}
}
