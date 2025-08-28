package garage.voiture;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class VoitureServiceImpl implements VoitureService {

    private final VoitureRepository repo;

    public VoitureServiceImpl(VoitureRepository repo) {
        this.repo = repo;
    }

    @Override
    public Voiture creer(Voiture v) {
        if (repo.existsByImmatriculation(v.getImmatriculation())) {
            throw new IllegalArgumentException("Immatriculation déjà utilisée !");
        }
        return repo.save(v);
    }

    @Override
    @Transactional(readOnly = true)
    public Voiture lire(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Voiture non trouvée"));
    }

    @Override
    public List<Voiture> lireTout() {
        return repo.findAll();
    }

    @Override
    public Voiture modifier(Long id, Voiture v) {
        Voiture existante = lire(id);
        existante.setMarque(v.getMarque());
        existante.setModele(v.getModele());
        existante.setAnnee(v.getAnnee());
        existante.setImmatriculation(v.getImmatriculation());
        existante.setPrix(v.getPrix());
        return repo.save(existante);
    }

    @Override
    public void supprimer(Long id) {
        repo.deleteById(id);
    }
}