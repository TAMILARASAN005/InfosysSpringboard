package staticKeyword;
class Loan{
    int loanNo;
    int accountNo;
    int customerNo;
    float loanAmount;
    int loanDuration;
    float interest;

    public static int getLoanCounter() {
        return loanCounter;
    }

    static int loanCounter;
    Loan(){
        loanCounter++;
    }
    Loan(int accountNo,int customerNo, float loanAmount, int loanDuration, float interest){
        loanCounter++;
    }
}
public class LoanTester {
    static void main(String[] args) {
        Loan loan = new Loan();
        System.out.println(loan.getLoanCounter());
        Loan loan2 = new Loan();
        System.out.println(loan2.getLoanCounter());
        Loan loan3 = new Loan(123,1245,2345.f,2,4.5f);
        System.out.println(loan3.getLoanCounter());
    }
}
