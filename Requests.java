package com.example.emergency.api;
import com.example.emergency.domain.*;
import jakarta.validation.constraints.*;
public final class Requests {
  private Requests(){}
  public record CreateResponder(@NotBlank String name,@NotBlank String specialization,@NotBlank String phone,@DecimalMin("-90") @DecimalMax("90") double latitude,@DecimalMin("-180") @DecimalMax("180") double longitude){}
  public record LocationUpdate(@DecimalMin("-90") @DecimalMax("90") double latitude,@DecimalMin("-180") @DecimalMax("180") double longitude){}
  public record StatusUpdate(@NotNull ResponderStatus status){}
  public record CreateIncident(@NotBlank String title,@NotBlank String description,@DecimalMin("-90") @DecimalMax("90") double latitude,@DecimalMin("-180") @DecimalMax("180") double longitude,@NotNull Severity severity){}
  public record IncidentStatusUpdate(@NotNull IncidentStatus status){}
}
