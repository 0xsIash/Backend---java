package task4;

public class Main {
    public static void main(String[] args) {

        // Create 3 Employees
        Employee e1 = new Employee(1L, "Ahmed", 25);
        Employee e2 = new Employee(2L, "Mona", 30);
        Employee e3 = new Employee(3L, "Ali", 28);

        // Create 3 Phones
        Phone p1 = new Phone(1L, "01012345678");
        Phone p2 = new Phone(2L, "01112345678");
        Phone p3 = new Phone(3L, "01212345678");

        // Set relationships
        e1.setPhone(p1);
        e2.setPhone(p2);
        e3.setPhone(p3);

        p1.setEmployee(e1);
        p2.setEmployee(e2);
        p3.setEmployee(e3);

        // Print
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);
        System.out.println("===================================");

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println("===================================");

        System.out.println(e1.getPhone());
        System.out.println(e2.getPhone());
        System.out.println(e3.getPhone());
        System.out.println("===================================");

        System.out.println(p1.getEmployee());
        System.out.println(p2.getEmployee());
        System.out.println(p3.getEmployee());
    }
}