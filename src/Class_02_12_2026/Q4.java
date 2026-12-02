package Class_02_12_2026;
//print table of a number inutby user.
import java.util.*;
public class Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum =0;
        for (int i =1; i<=10;i++){
            sum = n*i;
            System.out.println(sum);
        }

    }
}
