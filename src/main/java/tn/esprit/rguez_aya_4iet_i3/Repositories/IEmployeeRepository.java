package tn.esprit.rguez_aya_4iet_i3.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.lang.Contract;
import tn.esprit.rguez_aya_4iet_i3.Domain.Employee;

public interface IEmployeeRepository extends JpaRepository<Employee,Long> {
}
