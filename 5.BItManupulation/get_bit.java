package BItManupulation;

import java.util.Scanner;

public class get_bit {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = sc.nextInt();

        System.out.println("Enter the position to find the bit : ");
        int posi = sc.nextInt();

        int bitmask = 1<<posi;

        if((bitmask & num) == 0){
            System.out.println("The bit is 0.");
        }
        else{
            System.out.println("The bit is 1.");
        }
    }
}
