package Conditional_Statements;

import java.util.*;

public class ODD {
    public static void main(String [] args){
        System.out.println("Enter the number: ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        System.out.print(num);

        if(num % 2 == 0){
            System.out.println(" is a even number.\n");
        }
        else{
            System.out.println(" is a odd number.\n");
        }

    }
}
