package tn.esprit.rguez_aya_4iet_i3.Web.Dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.rguez_aya_4iet_i3.Domain.Vehicule;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    @Mapping(target = "idVehicule", source = "idVehicule")
    @Mapping(target = "immatriculation", source = "immatriculation")//target vehicule response dto , source vehicule de base
    @Mapping(target = "marque", source = "marque")
    @Mapping(target = "models", source = "modele")
    @Mapping(target = "categorie", source = "categorie")
    @Mapping(target = "tarifJournaliser", source = "tarifJournalier")
    @Mapping(target = "nomAgence", source = "agence.nom")
    VehiculeDto toDto(Vehicule vehicule);

    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(target = "immatriculation", source = "immatriculation")
    @Mapping(target = "marque", source = "marque")
    @Mapping(target = "modele", source = "models")
    @Mapping(target = "categorie", source = "categorie")
    @Mapping(target = "tarifJournalier", source = "tarifJournalier")
    @Mapping(target = "statut", ignore = true)
    @Mapping(target = "equipments", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Vehicule toEntity(VehiculeRequestDto vehiculeRequestDto);

}