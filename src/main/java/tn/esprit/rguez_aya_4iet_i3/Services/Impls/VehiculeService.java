package tn.esprit.rguez_aya_4iet_i3.Services.Impls;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.rguez_aya_4iet_i3.Domain.Agence;
import tn.esprit.rguez_aya_4iet_i3.Domain.Equipement;
import tn.esprit.rguez_aya_4iet_i3.Domain.Vehicule;
import tn.esprit.rguez_aya_4iet_i3.Repositories.IAgenceRepository;
import tn.esprit.rguez_aya_4iet_i3.Repositories.IEquipementRepository;
import tn.esprit.rguez_aya_4iet_i3.Repositories.IVehiculeRepository;
import tn.esprit.rguez_aya_4iet_i3.Services.IVehiculeService;
import tn.esprit.rguez_aya_4iet_i3.Web.Dto.VehiculeDto;
import tn.esprit.rguez_aya_4iet_i3.Web.Dto.VehiculeMapper;

import java.util.List;
@Service
@RequiredArgsConstructor
public class VehiculeService implements IVehiculeService {


    private final IVehiculeRepository vehiculeRepository;
    private final AgenceService agenceService;
    private final IAgenceRepository IAgenceRepository;
    private final IEquipementRepository IEquipementRepository;
    private final VehiculeMapper vehiculeMapper;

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
    public Vehicule unAssignVehiculeToAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = getVehiculeById(idVehicule);
        Agence agence = IAgenceRepository.findById(idAgence).orElse(null);
        if (vehicule != null && agence != null) {
            //Affectation agence a vehicule
            vehicule.setAgence(null);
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

    @Override
    public Vehicule unAssignVehiculeToEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = getVehiculeById(idVehicule);
        Equipement equipement = IEquipementRepository.findById(idEquipement).orElse(null);
        if (vehicule != null && equipement != null) {
            vehicule.getEquipments().remove(equipement);
        }
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule addVehiculeAndAssignToAgence(Vehicule vehicule, Long idAgence) {
        Agence agence = IAgenceRepository.findById(idAgence).orElseThrow(()-> new RuntimeException("id not found"));
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule addVehiculeWithEquipementAndAssignToAgence(Vehicule vehicule, Long idAgence) {
        Agence agence = IAgenceRepository.findById(idAgence).orElseThrow(()-> new RuntimeException("id not found"));
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public VehiculeDto toDTO(Vehicule vehicule) {
        if (vehicule == null) {
            return null;
        }
        return vehiculeMapper.toDto(vehicule);
    }

    //@Override
    //public VehiculeDto toDTO(Vehicule vehicule) {
       // VehiculeDto vehiculeDto = new VehiculeDto();
       // vehiculeDto.setImmatriculation(vehiculeDto.getImmatriculation());
       // vehiculeDto.setMarque(vehiculeDto.getMarque());
       // vehiculeDto.setModels(vehiculeDto.getModels());
       // vehiculeDto.setCategorie(vehiculeDto.getCategorie());
      //  vehiculeDto.setTarifJournaliser(vehiculeDto.getTarifJournaliser());
       // vehiculeDto.setNomAgence(vehiculeDto.getNomAgence());
      //  return vehiculeDto;
    //}

    @Override
    public VehiculeDto getVehiculeDtoById(Long id) {
        Vehicule vehicule = vehiculeRepository.findById(id).orElse(null);
        return toDTO(vehicule);
    }

}
