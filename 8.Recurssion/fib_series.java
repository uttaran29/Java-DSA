package Recurssion;

import java.util.*;

public class fib_series {
    public static void PrintFib(int a,int b,int n){
        if(n == 0){
            return;
        }
        int c = a+b;
        System.out.print(c+"\t");
        PrintFib(b, c, n-1);
    }
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number: ");
        int num = sc.nextInt();

        System.out.print("The fibonacci series is : 0   1\t");
        PrintFib(0, 1, num);
    }
}
