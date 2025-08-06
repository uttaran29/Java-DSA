package Functions;

import java.util.*;

public class sum {
    public static int add(int a,int b){
        return a+b;
    }
    public static void main(String[] args){
        System.out.println("Enter two numbers: ");

        Scanner sc = new Scanner(System.in);
        int c = sc.nextInt();
        int d = sc.nextInt();

        System.out.println("The sum of the two numbers is : "+add(c,d));
    }
}
