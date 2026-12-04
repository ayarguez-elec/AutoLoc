package tn.esprit.rguez_aya_4iet_i3.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.rguez_aya_4iet_i3.Domain.CategorieVehicule;
import tn.esprit.rguez_aya_4iet_i3.Domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule,Long> {
    List<Vehicule> findByCategorie(CategorieVehicule categorie);
    List<Vehicule> findByCategorieAndTarifJournalierBetween(CategorieVehicule categorie, BigDecimal min , BigDecimal max);
    List<Vehicule> findByCategorieAndAgence_Nom(CategorieVehicule categorie,String nomAgence);

    @Query("SELECT v FROM Vehicule v JOIN v.agence a WHERE v.categorie = :categorie AND a.nom = :nomAgence")
    List<Vehicule> findByCategorieAndAgenceNameWithQuery(
            @Param("categorie") CategorieVehicule categorie,
            @Param("nomAgence") String nomAgence
    );
}
