package BItManupulation;

import java.util.*;

public class set_bit {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number : ");
        int num = sc.nextInt();

        System.out.println("Enter the position to set the bit : ");
        int posi = sc.nextInt();

        int bitmask = 1<<posi;

        //int Num_new = (bitmask | num);

        int Num_new = (num | bitmask);

        System.out.println("The number after setting new bit is : "+Num_new+" .");

    }
}
