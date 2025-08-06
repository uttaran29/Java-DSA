package Functions;

import java.util.*;

public class product {

    public static int caculateProduct(int a,int b){
        return a*b;
    }
    public static void main(String [] args){
        System.out.println("Enter two integers:");

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("The product of the two number is : "+caculateProduct(a, b));
    }
}
