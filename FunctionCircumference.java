import java.util.*;
public class FunctionCircumference {
    public static Double GetCir(Double r){
        return 2 * 3.14 * r;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        double r = sc.nextDouble();
        System.out.println(GetCir(r) + " is the circumference of radius " + r);
    }
}
