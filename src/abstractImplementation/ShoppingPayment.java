package abstractImplementation;

public class ShoppingPayment extends RRPaymentServices{
    int counter;
    String paymentId;

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }
    ShoppingPayment(double balance,int customerId) {
        super(balance,customerId);

    }
    public void payBill(double amount){
       if(this.balance==amount){
           int min=0000,max=9999;
           int rno=min+(int)(Math.random()*(max-min+1));
           this.paymentId="S".concat(String.valueOf(rno));
           this.paymentId=paymentId;
           System.out.println("Congratulations!! Your payment of Rs.5000.0 is successfull with payment id "+this.paymentId);
       }
       else if(this.balance<amount){
           System.out.println("Excess amount entered!!.please try again");
       }
       else if(this.balance>amount){
           System.out.println("Insufficient amount entered!!.please try again");
       }
    }
}
