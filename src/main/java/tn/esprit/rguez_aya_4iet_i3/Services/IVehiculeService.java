package tn.esprit.rguez_aya_4iet_i3.Services;

import tn.esprit.rguez_aya_4iet_i3.Domain.CategorieVehicule;
import tn.esprit.rguez_aya_4iet_i3.Domain.Vehicule;
import tn.esprit.rguez_aya_4iet_i3.Web.Dto.VehiculeDto;
import tn.esprit.rguez_aya_4iet_i3.Web.Dto.VehiculeRequestDto;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    Vehicule createVehicule(Vehicule vehicule);
    Vehicule getVehiculeById(Long id);
    Vehicule updateVehicule(Vehicule vehicule);
    void deleteVehicule(Long id);
    List<Vehicule> getAllVehicules();
    Vehicule assignVehiculeToAgence(Long idVehicule,Long idAgence);

    Vehicule assignVehiculeToEquipement(Long idVehicule, Long idEquipement);

    Vehicule unAssignVehiculeToAgence(Long idVehicule, Long idAgence);

    Vehicule unAssignVehiculeToEquipement(Long idVehicule, Long idEquipement);

    Vehicule addVehiculeAndAssignToAgence(Vehicule vehicule, Long idAgence);

    Vehicule addVehiculeWithEquipementAndAssignToAgence(Vehicule vehicule,Long idAgence);

    VehiculeDto toDTO(Vehicule vehicule);

    VehiculeDto getVehiculeDtoById(Long id);

    Vehicule create(VehiculeRequestDto vehiculeRequestDto);

    List<Vehicule> getVehiculeByCategorie(CategorieVehicule categorie);
    List<Vehicule> getVehiculeByCategorieAndTarifJournalier (CategorieVehicule categorie, BigDecimal min , BigDecimal max);
    List<Vehicule> getVehiculeByCategorieAndAgenceName(CategorieVehicule categorie, String nomAgence);

    void alerte ();
}
