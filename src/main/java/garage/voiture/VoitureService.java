package garage.voiture;

import java.util.List;

public interface VoitureService {
    Voiture creer(Voiture v);
    Voiture lire(Long id);
    List<Voiture> lireTout();
    Voiture modifier(Long id, Voiture v);
    void supprimer(Long id);
}
