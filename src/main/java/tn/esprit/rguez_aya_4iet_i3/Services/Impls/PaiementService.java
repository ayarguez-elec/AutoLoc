package tn.esprit.rguez_aya_4iet_i3.Services.Impls;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.rguez_aya_4iet_i3.Domain.Paiement;
import tn.esprit.rguez_aya_4iet_i3.Repositories.IPaiementRepository;
import tn.esprit.rguez_aya_4iet_i3.Services.IPaiementService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaiementService implements IPaiementService  {

    private final IPaiementRepository paiementRepository;

    @Override
    public Paiement createPaiement(Paiement paiement) {
        return paiementRepository.save(paiement);
    }

    @Override
    public Paiement getPaiementById(Long id) {
        return paiementRepository.findById(id).orElse(null);
    }

    @Override
    public Paiement updatePaiement(Paiement paiement) {
        return paiementRepository.save(paiement);
    }

    @Override
    public void deletePaiement(Long id) {
        paiementRepository.deleteById(id);
    }

    @Override
    public List<Paiement> getAllPaiements() {
        return paiementRepository.findAll();
    }
}