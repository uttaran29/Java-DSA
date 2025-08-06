package BItManupulation;

import java.util.Scanner;

public class clear_bit {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number : ");
        int num = sc.nextInt();

        System.out.println("Enter the position to clear the bit : ");
        int posi = sc.nextInt();

        int bitMask = 1<<posi;

        int New_num = (num & (~bitMask));

        System.out.println("After clearing the bit the new number is : "+New_num+" .");
    }
}
