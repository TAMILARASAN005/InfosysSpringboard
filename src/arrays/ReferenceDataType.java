package arrays;

import com.sun.security.jgss.GSSUtil;

import java.util.Scanner;

import static java.lang.System.in;

public class ReferenceDataType {
    static void main(String[] args) {
        Scanner input = new Scanner(in);
        System.out.println("enter no of Employes");
        int noOfEmployees = input.nextInt();
        Employee[] employees = new Employee[noOfEmployees];
        for (int i = 0; i < noOfEmployees; i++) {
            System.out.println("enter employee Id " + (i + 1));
           int id= input.nextInt();
           employees[i].setId(id);
            System.out.println("enter employee Name " + (i + 1));
            String name=input.next();
            employees[i].setName(name);
            System.out.println("enter employee Salary " + (i + 1));
            Double salary=input.nextDouble();
            employees[i].setSalary(salary);
            employees[i]=new Employee(id,name,salary);
        }
        double average=0;
        for(Employee employee:employees){
            System.out.println("Employee ID : "+employee.getId()+"\nEmployee Name:"+employee.getName()+"\nEmployee Salary : "+employee.getSalary());
            average+=employee.getSalary();

        }
        average/=noOfEmployees;
        System.out.println("The average salary of the Employee is :"+average);
    }
}
