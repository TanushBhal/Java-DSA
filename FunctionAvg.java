import java.util.Scanner;

public class FunctionAvg {
    public static double Avg(double a,double b, double c){
        return (a+b+c)/3;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a = sc.nextInt();
        double b = sc.nextInt();
        double c = sc.nextInt();
        System.out.println(Avg(a, b, c));
        sc.close();
    }
}
