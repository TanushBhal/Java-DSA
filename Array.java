import java.util.*;
public class Array {
    public static void main(String[] args) {
        //int[] marks = new int[3];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array: ");
        int size = sc.nextInt();
        int[] marks = new int[size];
        //marks[0] = 1;
        //marks[1] = 2;
        //marks[2] = 3;    
       // System.out.println(marks[0]);
       // System.out.println(marks[1]);
       // System.out.println(marks[2]);
       System.out.println("Enter numbers in the array: ");
       for(int i=0;i<size;i++){
        marks[i] = sc.nextInt();
       }
       System.out.println("This is the array rn: ");
       for(int i=0;i<size;i++){
        System.out.print(" "+marks[i]);
       }
    }
}
