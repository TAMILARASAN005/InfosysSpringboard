package inheritance;

import java.util.Scanner;

public class EmployeeRecords {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Permanent Employee");
        PermanentEmployee pe = new PermanentEmployee();
        System.out.println("Enter Employee ID");
        pe.setEmpId(input.nextInt());
        System.out.println("Enter Employee Name");
        pe.setName(input.next());
        System.out.println("Enter Basic Pay");
        pe.setBasicPay(input.nextDouble());
        System.out.println("Enter HRA");
        pe.setHra(input.nextDouble());
        System.out.println("Enter experience");
        pe.setExperience(input.nextInt());

        System.out.println("Contract Employee");
        ContractEmployee ce = new ContractEmployee();
        System.out.println("Enter Employee ID");
        ce.setEmpId(input.nextInt());
        System.out.println("Enter Employee Name");
        ce.setName(input.next());
        System.out.println("Enter Wages");
        ce.setWages(input.nextInt());
        System.out.println("Enter Hours");
        ce.setHours(input.nextInt());
        pe.calculateSalary();
        ce.calculateSalary();
    }
}
