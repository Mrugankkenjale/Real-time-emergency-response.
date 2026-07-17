package com.example.emergency.api;
import com.example.emergency.service.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api")
public class EmergencyController {
  private final ResponderService responders;private final IncidentService incidents;
  public EmergencyController(ResponderService r,IncidentService i){responders=r;incidents=i;}
  @PostMapping("/responders") @ResponseStatus(HttpStatus.CREATED) public Responses.Responder createResponder(@Valid @RequestBody Requests.CreateResponder q){return responders.create(q);}
  @GetMapping("/responders") public List<Responses.Responder> responders(){return responders.list();}
  @PatchMapping("/responders/{id}/location") public Responses.Responder location(@PathVariable Long id,@Valid @RequestBody Requests.LocationUpdate q){return responders.location(id,q);}
  @PatchMapping("/responders/{id}/status") public Responses.Responder responderStatus(@PathVariable Long id,@Valid @RequestBody Requests.StatusUpdate q){return responders.status(id,q.status());}
  @PostMapping("/incidents") @ResponseStatus(HttpStatus.CREATED) public Responses.Incident incident(@Valid @RequestBody Requests.CreateIncident q){return incidents.createAndDispatch(q);}
  @GetMapping("/incidents") public List<Responses.Incident> incidents(){return incidents.list();}
  @PatchMapping("/incidents/{id}/status") public Responses.Incident incidentStatus(@PathVariable Long id,@Valid @RequestBody Requests.IncidentStatusUpdate q){return incidents.status(id,q.status());}
  @GetMapping("/dashboard") public Responses.Dashboard dashboard(){return incidents.dashboard();}
}
