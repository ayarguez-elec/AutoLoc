package tn.esprit.rguez_aya_4iet_i3.Web.Dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.rguez_aya_4iet_i3.Domain.Vehicule;
import tn.esprit.rguez_aya_4iet_i3.Web.Dto.VehiculeDto;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    @Mapping(target = "immatriculation", source = "immatriculation")
    @Mapping(target = "marque", source = "marque")
    @Mapping(target = "models", source = "modele")
    @Mapping(target = "categorie", source = "categorie")
    @Mapping(target = "tarifJournaliser", source = "tarifJournalier")
    @Mapping(target = "nomAgence", source = "agence.nom")
    VehiculeDto toDto(Vehicule vehicule);
}