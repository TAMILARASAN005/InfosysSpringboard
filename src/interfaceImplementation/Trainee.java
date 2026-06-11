package interfaceImplementation;

public class Trainee implements DataProvider {
    int marksSecured;
    Trainee(int marksSecured) {
        this.marksSecured = marksSecured;
    }
    @Override
    public void calcPercentage() {
        if(marksSecured<=8000){
        float avg=(float)marksSecured/(float)80;
        System.out.println("the total aggregate percentage secured is "+(float)avg);}
        else{
            System.out.println("Please enter the correct marks");
        }
    }
}
