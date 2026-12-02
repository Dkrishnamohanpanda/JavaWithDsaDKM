package Class_02_12_2026;
//Make a Calculator. Take 2 numbers (a & b) from the user and an operation as follows :
//        1 : + (Addition) a + b
//2 : - (Subtraction) a - b
//3 : * (Multiplication) a * b
//4 : / (Division) a / b
//5 : % (Modulo or remainder) a % b
//Calculate the result according to the operation given and display it to the user.
import java.util.*;

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        int sum = a+b;
        System.out.println(sum);

        int minus = a-b;
        System.out.println(minus);

        int mul = a*b;
        System.out.println(mul);

        int div = a/b;
        System.out.println(div);

        int mod = a%b;
        System.out.println(mod);

    }
}
