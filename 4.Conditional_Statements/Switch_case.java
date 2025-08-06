package Conditional_Statements;

import java.util.Scanner;

public class Switch_case {
    public static void main(String[] args){

        int a = 0;
        
        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();

        switch(a){
            case 1:
            System.out.println('1');
            break;
            case 2:
            System.out.println("2");
            break;
            case 3:
            System.out.println("3");
            break;

            default: System.out.println("Invalid input.");
            break;
        }


    }
    
}
