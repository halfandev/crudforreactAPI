package tutorial.apiforReactDev.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tutorial.apiforReactDev.model.Employee;
import tutorial.apiforReactDev.service.EmployeeService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/employee")
public class EmployeeController {
    @Autowired
    private EmployeeService service;

    @PostMapping
    public Employee saveData(@RequestBody Employee employee){
        return service.saveEmployee(employee);
    }

    @GetMapping
    public List<Employee> getAll(){
        return service.getAll();
    }

    @GetMapping("{id}")
    public  Optional<Employee> getById(@PathVariable Integer id){

        return service.getById(id);
    }
    @DeleteMapping("{id}")
    public void deleteEmployee(@PathVariable Integer id){
        service.deleteById(id);
    }
    @PutMapping("{id}")
     Employee updateEmployee(@PathVariable Integer id,@RequestBody Employee employee){
        employee.setId(id);
        return service.saveEmployee(employee);
    }
}
