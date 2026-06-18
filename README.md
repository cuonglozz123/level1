OOP là phương pháp lập trình hướng đối tượng, xây dựng chương trình dựa trên các đối tượng gồm thuộc tính và hành vi.

1. Encapsulation (Đóng gói)

Che giấu dữ liệu và chỉ có thể truy cập thông qua getter/setter.

VD:
private String name;

public String getName() {
    return name;
}
2. Inheritance (Kế thừa)

Lớp con kế thừa thuộc tính và phương thức từ lớp cha.
VD:
class Person {}

class Employee extends Person {}
3. Polymorphism (Đa hình)
Có hai loại:

- Overloading (Nạp chồng)
- Overriding (Ghi đè)

Một đối tượng có nhiều cách thể hiện khác nhau. Đối tượng có cùng tên nhưng khác tham số truyền vào, khác kiểu trả về hay đối tượng có phương thức xử lý khác nhau.
Ví dụ Overloading:
public int sum(int a, int b)
{ 
	return a + b; 
}
public double sum(double a, double b) 
{ 
	return a + b; 
} 


Ví dụ Overriding:
Lớp cha:
public class Animal {
    public void sound() {
        System.out.println("Animal sound");
    }
}

Lớp con:
public class Dog extends Animal {
    @Override
    public void sound() {
        System.out.println("Gâu gâu");
    }
}
4. Abstraction (Trừu tượng)

Ẩn chi tiết phức tạp, chỉ cung cấp chức năng, thuộc tính cốt lõi cần thiết.

abstract class Employee {
    public abstract double calculateSalary();
}