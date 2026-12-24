import java.util.*;
public class ArrayIndexFinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array: ");
        int size = sc.nextInt();
        int[] marks = new int[size];
        System.out.println("Enter numbers in array: ");
        for(int i=0;i<marks.length;i++){
            marks[i] = sc.nextInt();
        }
        System.out.println("Enter number to find: ");
        int x = sc.nextInt();
        for(int i=0;i<marks.length;i++){
            if (marks[i] == x){
                System.out.println(x +" is at index "+ i);
            }
        }
    }
}
