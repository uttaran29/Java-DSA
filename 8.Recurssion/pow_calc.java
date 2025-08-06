package Recurssion;

import java.util.Scanner;

public class pow_calc {
    /*public static int clacPowe(int n,int p){
        if(n == 0){
            return 0;
        }
        if(p == 0){
            return 1;
        }

        int calcPow1 = clacPowe(n, p-1);
        int calc = n*calcPow1;
        return calc;

    }*/

    public static int clacPowe(int n,int p){
        if(n == 0){
            return 0;
        }
        if(p == 0){
            return 1;
        }

        if(p%2 == 0){
            return clacPowe(n, p/2)*clacPowe(n, p/2);
        }
        else{
            return clacPowe(n, p/2)*clacPowe(n, p/2)*n;
        }

    }

    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number :");
        int num = sc.nextInt();

        System.out.println("Enter the power : ");
        int pow = sc.nextInt();

        System.out.println("The calucated power is : "+clacPowe(num, pow)+" .");

    }
}
