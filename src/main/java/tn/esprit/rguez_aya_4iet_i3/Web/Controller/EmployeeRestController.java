package tn.esprit.rguez_aya_4iet_i3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.rguez_aya_4iet_i3.Domain.Employee;
import tn.esprit.rguez_aya_4iet_i3.Services.Impls.EmployeeService;

import java.util.List;

@Tag(name="Employee", description="Gestion des Employés")
@RequiredArgsConstructor
@RestController
@RequestMapping("/Employee")
public class EmployeeRestController {
    private final EmployeeService employeeService;
    @Operation(summary="Ajouter un Employé")
    @PostMapping
    public void createEmployee(@RequestBody Employee employee) {
        employeeService.createEmployee(employee);
    }
    @Operation(summary="Récupérer un Employé par identifiant")
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {
        return employeeService.getEmployeeById(id);
    }
    @Operation(summary="Modifier un Employé")
    @PutMapping
    public Employee updateEmployee(@RequestBody Employee employee) {
        return employeeService.updateEmployee(employee);
    }
    @Operation(summary="Supprimer un Employé par id")
    @DeleteMapping("{id}")
    public void deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
    }
    @Operation(summary="Récupérer la liste complète des Employés")
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }
}