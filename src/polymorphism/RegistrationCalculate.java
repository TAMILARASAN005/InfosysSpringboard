package polymorphism;

import java.util.Scanner;

public class RegistrationCalculate {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String customerName = input.nextLine();
        long telephone[]=new long[2];
        for(int i=0;i<2;i++){
            System.out.println("Enter your telephone number "+(i+1)+": ");
            telephone[i]=input.nextLong();
        }
        System.out.println("1.passport Number"+"\n2.License number and pan card number."+
                "\n3.Voter id and license number."+
                "\n4.Pan card and voter id.");
        Registration registration;
        int choice=input.nextInt();
        switch(choice){
            case 1:
                System.out.print("Enter passport number:");
                String passportNumber=input.next();
                registration=new Registration(customerName,passportNumber,telephone);
                break;
                case 2:
                    System.out.println("Enter License Number:");
                    int licenseNumber=input.nextInt();
                    System.out.print("Enter pan card number:");
                    String panCardNumber=input.next();
                    registration=new Registration(customerName,licenseNumber,panCardNumber,telephone);
                    break;
                    case 3:
                        System.out.println("Enter voter id:");
                        int voterId=input.nextInt();
                        System.out.println("Enter License Number");
                        int licenseNumber1=input.nextInt();
                        registration=new Registration(customerName,voterId,licenseNumber1,telephone);
                        break;
            case 4:
                System.out.println("Enter voter id:");
                    int voterId1=input.nextInt();
                System.out.print("Enter pan card number:");
                String panCardNumber1=input.next();
                registration=new Registration(customerName,panCardNumber1,voterId1,telephone);
                break;
                default:
                    System.out.println("Invalid choice.");
        }
    }
}
