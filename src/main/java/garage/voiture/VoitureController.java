package garage.voiture;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/voitures")
public class VoitureController {

    private final VoitureService service;

    public VoitureController(VoitureService service) {
        this.service = service;
    }

    @GetMapping
    public List<Voiture> getAllVoitures() {
        return service.lireTout();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Voiture> getVoitureById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.lire(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public Voiture createVoiture(@RequestBody Voiture v) {
        return service.creer(v);
    }

    @PutMapping("/{id}")
    public Voiture updateVoiture(@PathVariable Long id, @RequestBody Voiture v) {
        return service.modifier(id, v);
    }
    @DeleteMapping("/{id}")
    public void deleteVoiture(@PathVariable Long id) {
        service.supprimer(id);
    }
}
