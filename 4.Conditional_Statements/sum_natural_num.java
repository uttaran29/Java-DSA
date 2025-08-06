package Conditional_Statements;

import java.util.*;

public class sum_natural_num {
    public static void main(String [] args){

        System.out.println("Enter the natural number upto you want the sum:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int sum = 0;
        int i = 0;

        while(i<=n){
            sum = sum+i;
            i++;
        }

        System.out.println(sum);
    }
}
