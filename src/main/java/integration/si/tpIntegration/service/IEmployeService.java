package integration.si.tpIntegration.service;

import integration.si.tpIntegration.entity.Employe;
import integration.si.tpIntegration.repository.EmployeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

public interface IEmployeService {

    public List<Employe> showEmploye();

    public Employe saveEmploye(Employe employe);

    public Employe getOneEmploye(Long id);

    public Employe updateEmploye(Long id, Employe employe);

    public String deleteEmploye(Long id);
}

