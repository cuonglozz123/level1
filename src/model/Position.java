/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author cuong
 */
public class Position {
    private String idPosition;
    private String namePosition;
    private Double allowance;

    public Position() {
    }

    public Position(String idPosition, String namePosition, Double allowance) {
        this.idPosition = idPosition;
        this.namePosition = namePosition;
        this.allowance = allowance;
    }

    @Override
    public String toString() {
        return "Position{" + "idPosition=" + idPosition + ", namePosition=" + namePosition + ", allowance=" + allowance + '}';
    }

    public String getIdPosition() {
        return idPosition;
    }

    public void setIdPosition(String idPosition) {
        this.idPosition = idPosition;
    }

    public String getNamePosition() {
        return namePosition;
    }

    public void setNamePosition(String namePosition) {
        this.namePosition = namePosition;
    }

    public Double getAllowance() {
        return allowance;
    }

    public void setAllowance(Double allowance) {
        this.allowance = allowance;
    }
    
}
