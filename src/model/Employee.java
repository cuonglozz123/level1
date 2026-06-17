/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author cuong
 */
public class Employee {
    private String idEmp;
    private String nameEmp;
    private boolean gender;
    private Integer experienceYears;
    private Department department;
    private Position position;

    public Employee() {
    }

    public Employee(String idEmp, String nameEmp, boolean gender, Integer experienceYears, Department department, Position position) {
        this.idEmp = idEmp;
        this.nameEmp = nameEmp;
        this.gender = gender;
        this.experienceYears = experienceYears;
        this.department = department;
        this.position = position;
    }

    public String getIdEmp() {
        return idEmp;
    }

    public void setIdEmp(String idEmp) {
        this.idEmp = idEmp;
    }

    public String getNameEmp() {
        return nameEmp;
    }

    public void setNameEmp(String nameEmp) {
        this.nameEmp = nameEmp;
    }

    public boolean isGender() {
        return gender;
    }

    public void setGender(boolean gender) {
        this.gender = gender;
    }

    public Integer getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(Integer experienceYears) {
        this.experienceYears = experienceYears;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    @Override
    public String toString() {
        return "Employee{" + "idEmp=" + idEmp + ", nameEmp=" + nameEmp + ", gender=" + gender + ", experienceYears=" + experienceYears + ", department=" + department + ", position=" + position + ", salary=" + calculateSalary() +'}';
    }
    public double calculateSalary(){
        Double salary;
        salary = experienceYears*2000000.0;
        if(experienceYears>5){
            salary+=1500000.0;
        }else{
            salary+=500000.0;
        }
        return salary;
    }
}
