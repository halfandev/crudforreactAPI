package tutorial.apiforReactDev.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tutorial.apiforReactDev.model.Employee;
import tutorial.apiforReactDev.repository.EmployeeRepository;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    @Autowired
   private  EmployeeRepository repository;


    public Employee saveEmployee(Employee employee) {
        return repository.save(employee);
    }

   public  Optional<Employee> getById(Integer id) {
        return repository.findById(id);
    }

    public void deleteById(Integer id) {
        repository.deleteById(id);
    }

    public List<Employee> getAll() {
        return repository.findAll();
    }
}
