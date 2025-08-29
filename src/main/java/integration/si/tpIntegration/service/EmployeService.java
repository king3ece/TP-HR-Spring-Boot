package integration.si.tpIntegration.service;

import integration.si.tpIntegration.entity.Employe;
import integration.si.tpIntegration.repository.EmployeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeService implements IEmployeService{
    @Autowired
    private EmployeRepository employeRepository;

    @Override
    public List<Employe> showEmploye() {

        return employeRepository.findAll();
    }

    @Override
    public Employe saveEmploye(Employe employe) {

        return employeRepository.save(employe);
    }

    @Override
    public Employe getOneEmploye(Long id) {

        return employeRepository.findById(id).get();
    }

    @Override
    public Employe updateEmploye(Long id, Employe employe){

        return employeRepository.findById(id)
                .map(employeData -> {
                    employeData.setNom(employe.getNom());
                    employeData.setPrenom(employe.getPrenom());
                    employeData.setDnaissance(employe.getDnaissance());
                    employeData.setSexe(employe.getSexe());
                    return employeRepository.save(employeData);
                }).orElseThrow(()->new RuntimeException("Employe non trouvé"));
    }

    @Override
    public String deleteEmploye(Long id) {
        employeRepository.deleteById(id);
        return "Employe deleted";
    }

}