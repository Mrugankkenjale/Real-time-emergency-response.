package com.example.emergency.api;
import com.example.emergency.domain.*;
import java.time.Instant;
public final class Responses {
  private Responses(){}
  public record Responder(Long id,String name,String specialization,String phone,double latitude,double longitude,ResponderStatus status,Instant lastSeen){public static Responder from(MedicalResponder r){return new Responder(r.getId(),r.getName(),r.getSpecialization(),r.getPhone(),r.getLatitude(),r.getLongitude(),r.getStatus(),r.getLastSeen());}}
  public record Incident(Long id,String title,String description,double latitude,double longitude,Severity severity,IncidentStatus status,Long assignedResponderId,Double responderDistanceKm,Integer estimatedArrivalMinutes,Instant createdAt,Instant resolvedAt){public static Incident from(EmergencyIncident i){return new Incident(i.getId(),i.getTitle(),i.getDescription(),i.getLatitude(),i.getLongitude(),i.getSeverity(),i.getStatus(),i.getAssignedResponderId(),i.getResponderDistanceKm(),i.getEstimatedArrivalMinutes(),i.getCreatedAt(),i.getResolvedAt());}}
  public record Dashboard(long openIncidents,long availableResponders,long activeDispatches,long resolvedIncidents){}
}
