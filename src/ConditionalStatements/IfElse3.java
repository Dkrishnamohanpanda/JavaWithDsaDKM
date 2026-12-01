package ConditionalStatements;
import java.util.*;

public class IfElse3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
//        if(a==b){
//            System.out.println("Number is equal");
//        }else{
//            if (a>b){
//                System.out.println("a is greter");
//            }else{
//                System.out.println("a is smaller");
//            }
//        }
        if(a==b){
            System.out.println("Equal");
        }else if(a>b){
            System.out.println("Greter");
        }else{
            System.out.println("Smaller");
        }

        }
    }

