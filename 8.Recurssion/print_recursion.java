package Recurssion;

import java.util.Scanner;

public class print_recursion {
    /*public static void PrintNum(int n){
        if(n == 0){
            return;
        }
        System.out.println(n);
        PrintNum(n-1);
    }*/
    public static void PrintNumRev(int m,int n){
        if(n == m+1){
            return;
        }

        System.out.println(n);
        PrintNumRev(m,n+1);
    }
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to print : ");
        int n = sc.nextInt();
        System.out.println();
        //PrintNum(n);
        System.out.println();
        PrintNumRev(n,1);
    }
}
