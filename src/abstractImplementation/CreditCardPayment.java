package abstractImplementation;

public class CreditCardPayment extends RRPaymentServices {
    int counter;
    String paymentId;
    double cashBack;
    double balanceDue;

    public double getBalanceDue() {
        return balanceDue;
    }

    public double getCashBack() {
        return cashBack;
    }

    public String getPaymentId() {
        return paymentId;
    }

    CreditCardPayment(double balance, int customerId){
        super(balance,customerId);
    }
    public void payBill(double amount){
        int payment=0000+(int)(Math.random()*(9999-0000+1));
        this.paymentId="C".concat(String.valueOf(payment));
        System.out.println("Payment Id: "+paymentId);
        if(amount>this.balance){
            this.cashBack=amount-this.balance;
            this.balanceDue=0.0;

        }
        else if(amount<this.balance){
            this.cashBack=0.0;
            this.balanceDue=this.balance-amount;
        }
        else if(amount<=0){
            this.balanceDue=this.balance;
            this.cashBack=0.0;
        }
        System.out.println("Congratulations!! You have successfully made a payment of rs."+amount+". Payment Details are");
        System.out.println("*****************************************************************************************************************");
        System.out.println("Customer Id: "+this.customerId);
        System.out.println("Payment Id: "+this.paymentId);
        System.out.println("Previous Due: Rs."+this.balance);
        System.out.println("Remaining Due: Rs."+this.balanceDue);
        System.out.println("cashBack wallet Balance: Rs."+this.cashBack);
    }
}
