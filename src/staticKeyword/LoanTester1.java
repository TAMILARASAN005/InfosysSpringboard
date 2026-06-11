package staticKeyword;
class Loan1{
    int loanNo;
    int accountNo;
    int customerNo;
    float loanAmount;
    int loanDuration;
    float interest;
    static int loanCounter;
    static{
        loanCounter=100;
    }
    public static int getLoanCounter() {
        return loanCounter;
    }


    Loan1(){
        loanCounter++;
    }
    Loan1(int accountNo,int customerNo, float loanAmount, int loanDuration, float interest){
        loanCounter++;
    }
}
public class LoanTester1 {
    static void main(String[] args) {
        Loan1 loan = new Loan1();
        System.out.println(loan.getLoanCounter());
        Loan1 loan2 = new Loan1();
        System.out.println(loan2.getLoanCounter());
        Loan1 loan3 = new Loan1(123,1245,2345.f,2,4.5f);
        System.out.println(loan3.getLoanCounter());
    }
}
