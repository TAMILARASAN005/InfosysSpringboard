package staticKeyword;
class Employee{
    private int point;
   Employee(int point){
       this.point = point;
   }
    public int getPoint() {
        return point;
    }

    public void setPoint(int point) {
        this.point = point;
    }
}

 class  PerformanceRating {
    private final static int OutStanding=5;
    private final static  int Good=4;
    private final static int Average =3;
    private final static int poor=2;

    static int calculatePerformance(Employee employee){
        Employee employee1 = employee;
        int point=employee.getPoint();

        if(point>=80 && point<=100){
            point=OutStanding;
        }
       else if(point>=60 &&point<=79){
            point=Good;
        }
        else if(point>=50 && point<=59){
            point=Average;
        }
        else if(point>=1 && point<=49){
            point=poor;
        }
        return point;
    }
}
public class PerformanceCalculator {
    static void main(String[] args) {
        Employee employee1 = new Employee(96);
        System.out.println("Rating :"+PerformanceRating.calculatePerformance(employee1));
        Employee employee2 = new Employee(78);
        System.out.println("Rating :"+PerformanceRating.calculatePerformance(employee2));
        Employee employee3 = new Employee(55);
        System.out.println("Rating :"+PerformanceRating.calculatePerformance(employee3));
    }
}
