package constructors;
class Chocolate{
    int barCode;
    String name;

    int weight;
    int cost;

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public int getBarCode() {
        return barCode;
    }

    public void setBarCode(int barCode) {
        this.barCode = barCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public int getCost() {
        return cost;
    }

    public void setCost(int cost) {
        this.cost = cost;
    }

    public Chocolate(){}
    public Chocolate(int barCode, String name, int weight, int cost){
        this.barCode=barCode;
        this.name=name;
       this.cost=cost;
        this.weight=weight;
    }
    void display(){
        System.out.println("Name: "+name);
        System.out.println("barCode:"+barCode);
        System.out.println("Weight: "+weight);
        System.out.println("Cost: "+cost);
    }

}
public class ModifyConstructor {
    static void main(String[] args) {
           Chocolate chocolate=new Chocolate(101,"Cadbury",12,10);
           chocolate.display();
           chocolate.setBarCode(102);
           chocolate.setName("Hershey");
           chocolate.setWeight(24);
           chocolate.setCost(50);
           chocolate.display();
    }
}
