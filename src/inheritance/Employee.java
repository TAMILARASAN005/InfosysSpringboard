package inheritance;

public class Employee {
    int empId;
   String name;
   double salary;

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}
class PermanentEmployee extends Employee {
   double basicPay;
  double  hra;
   int experience;
double variableComponent;
    public double getBasicPay() {
        return basicPay;
    }

    public void setBasicPay(double basicPay) {
        this.basicPay = basicPay;
    }

    public double getHra() {
        return hra;
    }

    public void setHra(double hra) {
        this.hra = hra;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }
    double getVariableComponent() {
        double variable=0.0;
        double percent=0;
        if(this.experience <3){
            this.variableComponent=this.basicPay*(0/100);
            System.out.println("The variable component is "+variable);
        }
        else if(this.experience >=3 && this.experience < 5){
            this.variableComponent=this.basicPay*((double)5/(double)100);

        }
        else if(this.experience >=5 && this.experience < 10){
            this.variableComponent=this.basicPay*((double)7/(double)100);

        }
        else if(this.experience >=10 ){
            this.variableComponent=this.basicPay*((double)12/(double)100);

        }
        return this.variableComponent;
    }
    void calculateSalary(){
        double total=this.basicPay+this.hra+getVariableComponent();
        System.out.println("Permanent Employee : your salary is: "+total);
    }
}
class ContractEmployee extends Employee {
    double wages;
    int hours;

    public double getWages() {
        return wages;
    }

    public void setWages(double wages) {
        this.wages = wages;
    }

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }
    void calculateSalary(){
        double total=this.wages*this.hours;
        System.out.println(" Contract Employee: your salary is: "+total);
    }
}
