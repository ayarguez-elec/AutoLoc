package tn.esprit.rguez_aya_4iet_i3.Services.Impls;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.rguez_aya_4iet_i3.Domain.Agence;
import tn.esprit.rguez_aya_4iet_i3.Domain.Equipement;
import tn.esprit.rguez_aya_4iet_i3.Domain.Vehicule;
import tn.esprit.rguez_aya_4iet_i3.Repositories.IAgenceRepository;
import tn.esprit.rguez_aya_4iet_i3.Repositories.IEquipementRepository;
import tn.esprit.rguez_aya_4iet_i3.Repositories.IVehiculeRepository;
import tn.esprit.rguez_aya_4iet_i3.Services.IVehiculeService;

import java.util.List;
@Service
@RequiredArgsConstructor
public class VehiculeService implements IVehiculeService {


    private final IVehiculeRepository vehiculeRepository;
    private final AgenceService agenceService;
    private final IAgenceRepository IAgenceRepository;
    private final IEquipementRepository IEquipementRepository;

    @Override
    public Vehicule createVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule getVehiculeById(Long id) {
        return vehiculeRepository.findById(id).orElse(null);
    }

    @Override
    public Vehicule updateVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteVehicule(Long id) {
        vehiculeRepository.deleteById(id);
    }

    @Override
    public List<Vehicule> getAllVehicules() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule assignVehiculeToAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = getVehiculeById(idVehicule);
        Agence agence = IAgenceRepository.findById(idAgence).orElse(null);
        if (vehicule != null && agence != null) {
            //Affectation agence a vehicule
            vehicule.setAgence(agence);
        }
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule assignVehiculeToEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = getVehiculeById(idVehicule);
        Equipement equipement = IEquipementRepository.findById(idEquipement).orElse(null);
        if (vehicule != null && equipement != null) {
            vehicule.getEquipments().add(equipement);
        }
        return vehiculeRepository.save(vehicule);
    }

}
