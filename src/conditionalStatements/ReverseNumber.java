package conditionalStatements;

import java.util.Scanner;

public class ReverseNumber {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an Number:");
        int number = sc.nextInt();
        int number1=number;
        int rev=0;
        int rem=0;
        while(number != 0){
           rem=number%10;
           rev=rev*10+rem;
           number=number/10;

        }
        System.out.println("Reverse of "+number1+" is "+rev);
    }
}
