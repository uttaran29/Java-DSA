package Recurssion.Advanced_Problems;

import java.util.Scanner;

public class Party_Guests {

    public static long callGuests(int n){
        if(n <= 1){
            return 1;
        }

        long way_1 = callGuests(n-1);

        long way_2 = (n-1) * callGuests(n-2);

        return way_1+way_2;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the numbers of the guests -->");
        int num = sc.nextInt();

        System.out.println("Number of ways to invite the guests are --> "+callGuests(num)+".");
        System.out.println();
    }
}
