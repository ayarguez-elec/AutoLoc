package tn.esprit.rguez_aya_4iet_i3.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.rguez_aya_4iet_i3.Domain.Reservation;
import tn.esprit.rguez_aya_4iet_i3.Domain.Vehicule;

public interface IReservationRepository extends JpaRepository<Reservation,Long> {
}
