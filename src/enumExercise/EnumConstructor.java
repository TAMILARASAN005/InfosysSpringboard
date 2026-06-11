package enumExercise;
enum Month{
    JANUARY(1),FEBRUARY(2),MARCH(3),APRIL(4),MAY(5),JUNE(6),JULY(7),AUGUST(8),SEPTEMBER(9),OCTOBER(10),NOVEMBER(11),DECEMBER(12);
private int value;
   private Month(int String) {
        this.value=value;
    }
    public int getValue() {
        return value;
    }
}
public class EnumConstructor {
    static void main(String[] args) {
        for(Month month : Month.values()){
            System.out.println("Month "+month.name()+"\t"+month.getValue());
        }
    }


}
