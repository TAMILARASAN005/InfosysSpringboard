package conditionalStatements;

import java.util.Arrays;

public class FunCalculator {
   static  boolean armStrongNumber(int number1){
        int number2 = number1;
        int perfectnum=0;
        while(number1>0){
            int rem=number1%10;
            perfectnum=perfectnum+(int)Math.pow(rem,((int)(Math.log10(number1))+1));
            number1=number1/10;
        }
        boolean isperfect=false;
        if(number2==perfectnum){

            isperfect=true;
        }
        return isperfect;
    }
    /*static boolean luckyNumber(int number){
       String str=String.valueOf(number);
//       boolean islucky=false;
       char[] arr=str.toCharArray();
       int sum=0;
       for(int i=1;i<arr.length;i+=2){
           int num=Integer.parseInt(String.valueOf(arr[i]));
           sum=sum+(int)Math.pow(num,2);
       }
//       islucky=sum%9==0?true:false;
//       return islucky;
        return sum%9==0;
        }*/
    static boolean luckyNumber(int number1){
        int[] arr=new int[(int)Math.log10(number1)+1];
        int length=arr.length-1;
        int sum=0;
        while(number1>0){
            int rem=number1%10;
            arr[length]=rem;

            number1=number1/10;
            length--;
        }
       if(number1>=10) {
           for (int i = 1; i < arr.length; i += 2) {
               sum = sum + (int) Math.pow(arr[i], 2);
           }
       }
        return sum%9==0;
    }
}
