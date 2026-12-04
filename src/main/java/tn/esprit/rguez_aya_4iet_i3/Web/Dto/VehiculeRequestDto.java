package tn.esprit.rguez_aya_4iet_i3.Web.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import tn.esprit.rguez_aya_4iet_i3.Domain.CategorieVehicule;

import java.math.BigDecimal;

@Getter
@Setter
public class VehiculeRequestDto {

    @NotBlank(message="immatriculation not blank")
    @Size(min=1,max=9,message="Verifie la taille de l'immatriculation")
    private String immatriculation;
    private String marque;
    private String models;
    private CategorieVehicule categorie;
    private BigDecimal tarifJournalier;

}