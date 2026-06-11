package arrays;

public class EmployeeAverage {
    static void main(String[] args) {
        double[] salary = {23500.0, 25080.0, 28760.0, 22340.0, 19890.0};
        double average=0;
       for(double i:salary){
            average+=i;
        }
        average/=salary.length;
        int max=0,min=0;
        for(double i:salary)
        {
            if(average<i)
            {
                max++;
            }else{
                min++;
            }
        }

        System.out.println("The average salary of the Employee is :"+average);
        System.out.println("The number of employees having salary greater than average is :"+max);
        System.out.println("The number of employees having salary lesser than average is :"+min);

    }
}
