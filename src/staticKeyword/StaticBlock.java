package staticKeyword;

import java.util.Arrays;

public class StaticBlock {
    int a=10;
    static {
        StaticBlock s = new StaticBlock();
        String[] arr = {"A", "B", "C", "D", "E"};
    }
    static void main(String[] args) {

        System.out.println("Hello World : ");
    }
}
