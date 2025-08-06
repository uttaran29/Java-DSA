package BItManupulation;

import java.util.Scanner;

public class update_bit {
    public static void main(String[] ags){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number : ");
        int num = sc.nextInt();

        System.out.println("Enter the position: ");
        int posi = sc.nextInt();

        System.out.println("Enter the bit to update : ");
        int bit = sc.nextInt();

        if(bit == 1){
            int bitmask = 1<<posi;
            int Num_new = (num | bitmask);
            System.out.println("The number after updating new number is : "+Num_new+" .");
        }
        else if(bit == 0){
            int bitMask = 1<<posi;
            int New_num = (num & (~bitMask));

            System.out.println("The number after updating new number is : "+New_num+" .");
        }
        else{
            System.out.println("you have entred a wrong bit.");
        }

    }
}
