package interfaceImplementation;

public class Intern implements DataProvider {
    int marksSecured;
    int graceMarks;
    Intern(int marksSecured, int graceMarks) {
        this.marksSecured = marksSecured;
        this.graceMarks = graceMarks;

    }
     public void calcPercentage(){
        int totalMaximumMarks=this.marksSecured+this.graceMarks;
        float avg;
       if(totalMaximumMarks<=8000){
           avg=(float)totalMaximumMarks/(float)80;
           System.out.println("the total aggregate percentage secured is "+avg);
       }
       else{
           System.out.println("please enter the correct marks");
       }
    }
}
