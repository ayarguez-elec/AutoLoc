package tn.esprit.rguez_aya_4iet_i3.Services.Impls;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.rguez_aya_4iet_i3.Domain.*;
import tn.esprit.rguez_aya_4iet_i3.Repositories.IAgenceRepository;
import tn.esprit.rguez_aya_4iet_i3.Repositories.IEquipementRepository;
import tn.esprit.rguez_aya_4iet_i3.Repositories.IVehiculeRepository;
import tn.esprit.rguez_aya_4iet_i3.Services.IVehiculeService;
import tn.esprit.rguez_aya_4iet_i3.Web.Dto.VehiculeDto;
import tn.esprit.rguez_aya_4iet_i3.Web.Dto.VehiculeMapper;
import tn.esprit.rguez_aya_4iet_i3.Web.Dto.VehiculeRequestDto;

import java.math.BigDecimal;
import java.util.List;
@Service
@RequiredArgsConstructor
@Slf4j
public class VehiculeService implements IVehiculeService {


    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository IAgenceRepository;
    private final IEquipementRepository IEquipementRepository;
    private final VehiculeMapper vehiculeMapper;

    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;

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

    //Méthode statique
    //@Override
    //public VehiculeDto toDTO(Vehicule vehicule) {
    // VehiculeDto vehiculeDto = new VehiculeDto();
    //vehiculeDto.setId(vehicule.getIdVehicule());
    // vehiculeDto.setImmatriculation(vehiculeDto.getImmatriculation());
    // vehiculeDto.setMarque(vehiculeDto.getMarque());
    // vehiculeDto.setModels(vehiculeDto.getModels());
    // vehiculeDto.setCategorie(vehiculeDto.getCategorie());
    //  vehiculeDto.setTarifJournaliser(vehiculeDto.getTarifJournaliser());
    // vehiculeDto.setNomAgence(vehiculeDto.getNomAgence());
    //  return vehiculeDto;
    //}

    @Override
    public VehiculeDto toDTO(Vehicule vehicule) {
        if (vehicule == null) {
            return null;
        }
        return vehiculeMapper.toDto(vehicule);
    }

    //Méthode dynamique (gérer par spring)
    @Override
    public VehiculeDto getVehiculeDtoById(Long id) {
        Vehicule vehicule = vehiculeRepository.findById(id).orElse(null);
        return toDTO(vehicule);
    }

    @Override
    public Vehicule create(VehiculeRequestDto vehiculeRequestDto) {
        Vehicule vehicule = vehiculeMapper.toEntity(vehiculeRequestDto);
        vehicule.setStatut(StatutVehicule.DISPONIBLE);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public List<Vehicule> getVehiculeByCategorie(CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> getVehiculeByCategorieAndTarifJournalier(CategorieVehicule categorie, BigDecimal min, BigDecimal max) {
        return vehiculeRepository.findByCategorieAndTarifJournalierBetween(categorie, min, max);
    }

    @Override
    public List<Vehicule> getVehiculeByCategorieAndAgenceName(CategorieVehicule categorie, String nomAgence) {
        // Call the @Query method from the repository
        return vehiculeRepository.findByCategorieAndAgenceNameWithQuery(categorie, nomAgence);
    }
    @Scheduled(cron="*/15 * * * * *")
    @Override
    public void alerte() {
        log.info("alerte");
    }

    //@Override
    //public List<Vehicule> getVehiculeByCategorieAndAgenceName(CategorieVehicule categorie, String nomAgence) {
    //    return vehiculeRepository.findByCategorieAndAgence_Nom(categorie,nomAgence);
    //}
}
