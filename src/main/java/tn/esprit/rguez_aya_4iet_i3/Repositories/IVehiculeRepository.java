package tn.esprit.rguez_aya_4iet_i3.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import tn.esprit.rguez_aya_4iet_i3.Domain.Vehicule;

public interface IVehiculeRepository extends JpaRepository<Vehicule,Long> {
}
