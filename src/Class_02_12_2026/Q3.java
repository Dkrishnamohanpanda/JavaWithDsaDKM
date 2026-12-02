package Class_02_12_2026;
//sum of first n natural number
import java.util.*;
public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum =0;
        for(int i=0;i<=n;i++){
            sum = sum+i;

        }
        System.out.println("sum of first "+n+" natural number is "+sum);
    }
}
