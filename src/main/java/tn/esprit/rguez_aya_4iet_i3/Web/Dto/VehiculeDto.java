package tn.esprit.rguez_aya_4iet_i3.Web.Dto;

import lombok.Getter;
import lombok.Setter;
import tn.esprit.rguez_aya_4iet_i3.Domain.CategorieVehicule;

import java.math.BigDecimal;
@Getter
@Setter

public class VehiculeDto {

    Long idVehicule;
    String immatriculation;
    String marque;
    String models;
    CategorieVehicule categorie;
    BigDecimal tarifJournaliser;
    String nomAgence;

}
