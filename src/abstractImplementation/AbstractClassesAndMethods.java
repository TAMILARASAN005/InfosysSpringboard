package abstractImplementation;

import java.util.Scanner;

public class AbstractClassesAndMethods {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter The Balance");
        double balance = input.nextDouble();
        System.out.println("Enter Customer ID");
        int customerId = input.nextInt();
        System.out.println("Enter Amount to Pay");
        double amount = input.nextDouble();
        System.out.println("1.CreditCard Payment\n2.Shopping payment");
        int choice = input.nextInt();
        if(choice==1){
            CreditCardPayment ccp=new CreditCardPayment(balance,customerId);

            ccp.payBill(amount);
        }
        else if(choice==2){
            ShoppingPayment spp=new ShoppingPayment(balance,customerId);
            spp.payBill(amount);
        }
    }
}
