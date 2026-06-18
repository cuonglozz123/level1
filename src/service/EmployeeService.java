/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import java.util.ArrayList;
import java.util.List;
import model.Department;
import model.Employee;
import model.Position;
import repository.EmployeeRepository;

/**
 *
 * @author cuong
 */
public class EmployeeService {

    private EmployeeRepository employeeRepository = new EmployeeRepository();

    public List<Employee> getAllEmployee() {
        return employeeRepository.getAllEmployees();
    }

    public void addEmployee(Employee e) {
        employeeRepository.addEmployee(e);
    }

    public void updateEmployee(String id, Employee employee) {
        boolean check;
        if (check = employeeRepository.updateEmployee(id, employee) == true) {
            System.out.println("Sửa nhân viên thành công!");
        } else {
            System.out.println("Sửa nhân viên không thành công!");
        }
    }

    public boolean findById(String id) {
        return employeeRepository.findById(id);
    }

    public void deleteEmployee(String id) {
        if (employeeRepository.deleteEmployee(id) == true) {
            System.out.println("Xóa thành công nhân viên: " + id);
        } else {
            System.out.println("Không tìm thấy nhân viên có ID: " + id);
        }
    }

    public void showDepartment() {
        employeeRepository.showDepartment();
    }

    public void showPosition() {
        employeeRepository.showPosition();
    }

    public void salaryById(String id) {
        employeeRepository.salaryById(id);
    }

    public void exportFile(String fileName) {
        if(employeeRepository.exportFile(fileName)==true){
            System.out.println("Xuất thành công file có tên: "+fileName);
        }else{
            System.out.println("Xuất file không thành công");
        }
    }
}
