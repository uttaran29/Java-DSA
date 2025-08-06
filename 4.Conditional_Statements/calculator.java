package Conditional_Statements;

import java.util.Scanner;

public class calculator {
    public static void main(String[] args){
        System.out.println("Enter two numbers :");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Enter 1: For adding the two number.");
        System.out.println("Enter 2: For the differece between two numbers");
        System.out.println("Enter 3: For the multipication between the numbers.");
        System.out.println("Enter 4: For the division between the numbers.");
        System.out.println("Enter 5: For the reaminder .");

        System.out.println("Enter your choice: ");

        int choice = sc.nextInt();

        switch(choice){
            case 1:
                int sum = a+b;
                System.out.print("The sum of the two numbers is : ");
                System.out.println(sum);
            break;
            case 2:
                int diff = a-b;
                System.out.print("The difference between the two numbers is : ");
                System.out.println(diff);
            break;
            case 3:
                int mult = a*b;
                System.out.print("The multipication between the two number is : ");
                System.out.println(mult);
            break;
            case 4:
                float div = a/b;
                System.out.print("The division between the number is : ");
                System.out.println(div);
            break;
            case 5:
                int rem = a%b;
                System.out.print("The reaminder is : ");
                System.out.println(rem);
            break;
            default:
                System.out.println("You have entered a wrong choice");;


        }

    }
    
}
