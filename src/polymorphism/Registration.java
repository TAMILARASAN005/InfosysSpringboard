package polymorphism;

import java.util.Arrays;

public class Registration {
    String customerName;
    String panCardNo;
    int voterId;
    String passportNo;
    int licenseNo;
    long[] telephoneNo;
    Registration(String customerName,String passportNo,long[] telephoneNo){
        this.customerName=customerName;
        this.passportNo=passportNo;
        this.telephoneNo=telephoneNo;
        displayName(customerName);
        System.out.println("Passport Number: "+passportNo);
        System.out.println("Telephone Number: "+ Arrays.toString(telephoneNo));

    }
    Registration(String customerName,int licenseNo,String panCardNo,long[] telephoneNo){
        this.customerName=customerName;
        this.panCardNo=panCardNo;
        this.licenseNo=licenseNo;
        this.telephoneNo=telephoneNo;
        displayName(customerName);
        System.out.println("LicenseNumber: "+licenseNo);
        System.out.println("Pan Card Number: "+panCardNo);
        System.out.println("Telephone Number: "+Arrays.toString(telephoneNo));
    }
    Registration(String customerName,int voterId,int licenseNo,long[] telephoneNo){
        this.customerName=customerName;
        this.voterId=voterId;
        this.licenseNo=licenseNo;
        this.telephoneNo=telephoneNo;
        displayName(customerName);
        System.out.println("VoterId: "+voterId);
        System.out.println("LicenseNumber: "+licenseNo);
        System.out.println("Telephone Number: "+Arrays.toString(telephoneNo));


    }
    Registration(String customerName,String panCardNo,int voterId,long[] telephoneNo){
        this.customerName=customerName;
        this.panCardNo=panCardNo;
        this.voterId=voterId;
        this.telephoneNo=telephoneNo;
        displayName(customerName);
        System.out.println("Pan Card Number: "+panCardNo);
        System.out.println("VoterId: "+voterId);
        System.out.println("Telephone Number: "+Arrays.toString(telephoneNo));
    }
    void displayName(String name){
        System.out.println("Congratulations "+name+"!!! you have been successfully registered for our services with the following details:");

    }

}
