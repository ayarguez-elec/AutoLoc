package tn.esprit.rguez_aya_4iet_i3.Services;

import tn.esprit.rguez_aya_4iet_i3.Domain.Vehicule;

import java.util.List;

public interface IVehiculeService {
    Vehicule createVehicule(Vehicule vehicule);
    Vehicule getVehiculeById(Long id);
    Vehicule updateVehicule(Vehicule vehicule);
    void deleteVehicule(Long id);
    List<Vehicule> getAllVehicules();
    Vehicule assignVehiculeToAgence(Long idVehicule,Long idAgence);
    Vehicule assignVehiculeToEquipement(Long idVehicule,Long idEquipement);

}
