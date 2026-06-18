/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import model.Department;
import model.Employee;
import model.Position;

/**
 *
 * @author cuong
 */
public class EmployeeRepository {

    private List<Employee> employees = new ArrayList<>();
    private List<Department> departments = new ArrayList<>();
    private List<Position> positions = new ArrayList<>();

    public EmployeeRepository() {
        loadData();
    }

    public void loadData() {
        Department d1 = new Department("D1", "Marketing");
        Department d2 = new Department("D2", "Dev");
        Department d3 = new Department("D3", "Sale");
        departments.add(d1);
        departments.add(d2);
        departments.add(d3);

        Position p1 = new Position("P1", "Nhân sự", 500000.0);
        Position p2 = new Position("P2", "Quản lý", 1000000.0);
        Position p3 = new Position("P3", "Giám đốc", 2000000.0);
        positions.add(p1);
        positions.add(p2);
        positions.add(p3);

        Employee e1 = new Employee("E1", "Nguyễn Mạnh Cường", true, 6, d2, p3);
        Employee e2 = new Employee("E2", "Nguyễn Mạnh Tuấn", true, 4, d1, p2);
        Employee e3 = new Employee("E3", "Nguyễn Mạnh Dũng", true, 7, d3, p1);
        Employee e4 = new Employee("E4", "Nguyễn Mạnh Dương", true, 7, d3, p1);
        Employee e5 = new Employee("E5", "Nguyễn Mạnh Hùng", true, 7, d3, p1);
        employees.add(e1);
        employees.add(e2);
        employees.add(e3);
        employees.add(e4);
        employees.add(e5);
    }

    public List<Employee> getAllEmployees() {
        return employees;
    }

    public void addEmployee(Employee e) {
        employees.add(e);
    }

    public boolean deleteEmployee(String id) {
        for (Employee e : employees) {
            if (id.equalsIgnoreCase(e.getIdEmp())) {
                employees.remove(e);
                return true;

            }
        }
        return false;
    }

    public boolean updateEmployee(String id, Employee employee) {
        for (Employee e : employees) {
            if (id.equalsIgnoreCase(e.getIdEmp())) {
                e.setIdEmp(employee.getIdEmp());
                e.setNameEmp(employee.getNameEmp());
                e.setGender(employee.isGender());
                e.setExperienceYears(employee.getExperienceYears());
                e.setDepartment(employee.getDepartment());
                e.setPosition(employee.getPosition());
                return true;
            }
        }
        return false;
    }

    public boolean findById(String id) {
        for (Employee e : employees) {
            if (id.equalsIgnoreCase(e.getIdEmp())) {
                return true;
            }
        }
        System.out.println("Không tìm thấy id: " + id);
        return false;
    }

    public void showDepartment() {
        System.out.println(departments);
    }

    public void showPosition() {
        System.out.println(positions);
    }
    
    public void salaryById(String id){
        for (Employee e : employees) {
            if(id.equalsIgnoreCase(e.getIdEmp())){
                double salary = e.calculateSalary();
                System.out.println("Lương nhân viên có id "+id+" là "+salary);
               return;
            }else{
                System.out.println("Không tìm thấy ID: "+id);
                return;
            }
        }
    }

    public boolean exportFile(String fileName) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));
            writer.write("=======Danh sách nhân viên=======");
            writer.newLine();
            for (Employee e : employees) {
                writer.write(e.toString());
                writer.newLine();
            }
            writer.write("=======Danh sách phòng ban=======");
            writer.newLine();
            for (Department d : departments) {
                writer.write(d.toString());
                writer.newLine();
            }
            writer.write("=======Danh sách vị trí=======");
            writer.newLine();
            for (Position p : positions) {
                writer.write(p.toString());
                writer.newLine();
            }
            writer.close();
            return true;
        } catch (Exception e) {
            System.out.println(e);
        }
        return false;
    }
}
