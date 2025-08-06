package Conditional_Statements;

import java.util.Scanner;

public class reverse_half_pyramid {
        public static void main(String [] args){
        System.out.println("Enter the number of rows:");

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i = n;i >= 1;i--){
            for(int j = i;j>=1;j--){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
