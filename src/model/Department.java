/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author cuong
 */
public class Department {
    private String idDept;
    private String nameDept;

    public Department() {
    }

    public Department(String idDept, String nameDept) {
        this.idDept = idDept;
        this.nameDept = nameDept;
    }

    public String getIdDept() {
        return idDept;
    }

    public void setIdDept(String idDept) {
        this.idDept = idDept;
    }

    public String getNameDept() {
        return nameDept;
    }

    public void setNameDept(String nameDept) {
        this.nameDept = nameDept;
    }

    @Override
    public String toString() {
        return "Department{" + "idDept=" + idDept + ", nameDept=" + nameDept + '}';
    }
    
}
