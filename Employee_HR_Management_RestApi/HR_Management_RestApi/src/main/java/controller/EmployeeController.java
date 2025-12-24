package controller;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.*;

import model.EmployeeModel;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private Map<Integer, EmployeeModel> employeeMap = new HashMap<>();

    // CREATE
    @PostMapping
    public EmployeeModel addEmployee(@RequestBody EmployeeModel employee) {
        employeeMap.put(employee.getId(), employee);
        return employee;
    }

    // READ ALL
    @GetMapping
    public Collection<EmployeeModel> getAllEmployee() {
        return employeeMap.values();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Object getEmployeeById(@PathVariable int id) {
        EmployeeModel emp = employeeMap.get(id);
        return (emp == null) ? "Employee not Found..!!" : emp;
    }

    // UPDATE
    @PutMapping("/{id}")
    public Object updateEmployee(@PathVariable int id,
                                 @RequestBody EmployeeModel updatedEmp) {

        EmployeeModel existing = employeeMap.get(id);
        if (existing == null) {
            return "Employee not Found..!!";
        }

        if (updatedEmp.getName() != null) {
            existing.setName(updatedEmp.getName());
        }

        if (updatedEmp.getDept() != null &&
                !updatedEmp.getDept().equals(existing.getDept())) {
            return "Department Cannot be Changed..!!";
        }

        if (updatedEmp.getDesign() != null) {
            if (updatedEmp.getSalary() <= existing.getSalary()) {
                return "Salary must increase to change Designation";
            }
            existing.setDesign(updatedEmp.getDesign());
        }

        if (updatedEmp.getSalary() > 0) {
            existing.setSalary(updatedEmp.getSalary());
        }

        return existing;
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id) {
        return (employeeMap.remove(id) != null)
                ? "Employee Deleted Successfully..!!"
                : "Employee not Found..!!";
    }
}
