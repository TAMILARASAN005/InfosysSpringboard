package typeCasting;

import java.util.Scanner;

public class DiscountAmount {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an BillId: ");
        int billId = sc.nextInt();
        System.out.println("Enter an CustomerId: ");
        int customerId = sc.nextInt();
        System.out.println("Enter an Discount");
        int discount = sc.nextInt();
        System.out.println("Enter an Bill Amount");
        double billAmount = sc.nextDouble();
        double discountpercent=((double) discount /100)*billAmount;
        double discountedBillAmount = billAmount - (((double) discount /100)*billAmount);
        System.out.println("Bill Id:"+billId+"\nCustomer Id:"+customerId+"\nFinal Amount:"+discountedBillAmount);
    }
}
