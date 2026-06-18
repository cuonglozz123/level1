/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication25;

import controller.EmployeeController;
import java.util.Scanner;
import model.Department;
import model.Employee;
import model.Position;

/**
 *
 * @author cuong
 */
public class Level1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Level1 l1 = new Level1();
        l1.showEmployee();
        int choose;
        do {

            System.out.println("========== HỆ THỐNG QUẢN LÝ NHÂN SỰ ==========\n"
                    + "1. Hiển thị danh sách nhân viên hiện tại\n"
                    + "2. Thêm mới một nhân viên\n"
                    + "3. Sửa thông tin nhân viên theo Mã\n"
                    + "4. Xóa nhân viên theo Mã\n"
                    + "5. Hiển thị danh sách Phòng ban\n"
                    + "6. Hiển thị danh sách Chức vụ\n"
                    + "7. Hiển thị lương của nhân viên theo Mã\n"
                    + "8. Xuất toàn bộ dữ liệu ra File text (có thì tốt)\n"
                    + "0. Thoát chương trình\n"
                    + "==============================================\n"
                    + "Mời bạn chọn chức năng (0-6):");
            choose = sc.nextInt();
            switch (choose) {
                case 1:
                    l1.showEmployee();
                    break;
                case 2:
                    l1.addEmployee();
                    break;
                case 3:
                    l1.updateEmployee();
                    break;
                case 4:
                    l1.deleteEmployee();
                    break;
                case 5:
                    l1.showDepartment();
                    break;
                case 6:
                    l1.showPosition();
                    break;
                case 7:
                    l1.salaryById();
                    break;
                case 8:
                    l1.exportFile();
                    break;
                case 0:
                    System.out.println("Đã thoát chương trình");
                    break;
                default:
                    System.out.println("Vui lòng chọn số menu có sẵn!");
            }
        } while (choose != 0);

    }
    Scanner sc = new Scanner(System.in);
    EmployeeController controller = new EmployeeController();

    private void showEmployee() {
        for (Employee e : controller.getAllEmployee()) {
            System.out.println(e);
        }
    }

    private void addEmployee() {

        controller.addEmployee(nhapThongTin());
    }

    private boolean inputnameEmp(String nameEmp) {
        if (nameEmp.isEmpty()) {
            return true;
        }
        return false;
    }

    private boolean inputexperienceYears(Integer experienceYears) {
        if (experienceYears <= 0) {
            return true;
        }
        return false;
    }

    private Employee nhapThongTin() {
        String nameEmp;
        boolean gender = false;
        Integer experienceYears;
        System.out.println("Nhap ID NV: ");
        String idEmp = sc.nextLine();
        do {
            System.out.println("Nhap ten NV: ");
            nameEmp = sc.nextLine();
        } while (inputnameEmp(nameEmp));
        while (true) {
            try {
                System.out.print("Nhap gioi tinh NV (true/false): ");
                gender = sc.nextBoolean();
                break;
            } catch (Exception e) {
                System.out.println("Loi: chi duoc nhap true hoac false!");
                sc.nextLine();
            }
        }
        do {
            System.out.println("Nam kinh nghiem: ");
            experienceYears = sc.nextInt();
            sc.nextLine();

        } while (inputexperienceYears(experienceYears));
        Department department = new Department("D45", "Kinh Doanh");
        Position position = new Position("p43", "LeuLeu", 500000.0);
        Employee e = new Employee(idEmp, nameEmp, gender, experienceYears, department, position);
        return e;
    }

    private void updateEmployee() {
        showEmployee();
        System.out.println("Nhập ID cần sửa: ");
        String idEm = sc.nextLine();
        if (controller.findById(idEm) == true) {
            controller.updateEmployee(idEm, nhapThongTin());
        } else {
            return;
        }
    }

    private void deleteEmployee() {
        System.out.println("Nhập id nhân viên cần xóa: ");
        String idEmp = sc.nextLine();
        controller.deleteEmployee(idEmp);
    }

    private void showDepartment() {
        controller.showDepartment();
    }

    private void showPosition() {
        controller.showPosition();
    }

    public void salaryById() {
        System.out.println("Nhập ID nhân viên: ");
        String idEmp = sc.nextLine();
        controller.salaryById(idEmp);
    }
    
    private void exportFile(){
        System.out.println("Vui lòng nhập tên file: ");
        String fileName = sc.nextLine();
        controller.exportFile(fileName);
    }
}
