package varags;

import java.util.Arrays;

public class varagsExercide {

    static void main(String[] args) {
      maxOfList(23,45,34,98,56,48);
        sortList(23,45,34,98,56,48);
        displayList(23,45,34,98,56,48);
        averageList(23,45,34,98,56,48);

    }
    static void maxOfList(int...arr){
        Arrays.sort(arr);
        System.out.println("maximum of Element:"+arr[arr.length-1]);
    }
   static void sortList(int...arr){
        Arrays.sort(arr);
        System.out.println("Sorted Array:"+Arrays.toString(arr));
    }
   static void displayList(int...arr) {
        System.out.println("Display Array:" + Arrays.toString(arr));
    }
    static void averageList(int...arr) {
        int sum=0;
        for(int i:arr){
            sum+=i;
        }
        System.out.println("Average of Array:"+(float)sum/(float)arr.length);
    }

}
