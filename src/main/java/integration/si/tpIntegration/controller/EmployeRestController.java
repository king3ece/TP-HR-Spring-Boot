package integration.si.tpIntegration.controller;

import integration.si.tpIntegration.entity.Employe;
import integration.si.tpIntegration.service.EmployeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employes")
public class EmployeRestController {
    @Autowired
    private EmployeService employeService;

    @GetMapping("/all")
    public List <Employe> listEmploye(){
        return employeService.showEmploye();
    }

    @GetMapping("/{id}")
    public Employe getEmploye(@PathVariable Long id){
        return employeService.getOneEmploye(id);
    }

    @PostMapping("/create")
    public Employe saveEmploye(@RequestBody Employe employe){
        return employeService.saveEmploye(employe);
    }

    @PutMapping("/update/{id}")
    public Employe updateEmploye(@PathVariable Long id, Employe employe){
        return employeService.updateEmploye(id, employe);
    }

    @DeleteMapping("/delete/{id}")
    public void supprimerEmploye(@PathVariable Long id){
        employeService.deleteEmploye(id);
    }
}
