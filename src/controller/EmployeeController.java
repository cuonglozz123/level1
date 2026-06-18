/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.List;
import model.Department;
import model.Employee;
import model.Position;
import service.EmployeeService;

/**
 *
 * @author cuong
 */
public class EmployeeController {
    EmployeeService service = new EmployeeService();

    public List<Employee> getAllEmployee(){
        return service.getAllEmployee();
    }
    public void addEmployee(Employee employee){
        service.addEmployee(employee);
    }

    public void updateEmployee(String id,Employee employee) {
        service.updateEmployee(id,employee);
    }
    public boolean findById(String id){
        return service.findById(id);
    }
    public void deleteEmployee(String id){
        service.deleteEmployee(id);
    }

    public void showDepartment() {
        service.showDepartment();
    }
    public void showPosition() {
        service.showPosition();
    }
    
    public void salaryById(String id) {
        service.salaryById(id);
    }

    public void exportFile(String fileName) {
        service.exportFile(fileName);
    }

}
