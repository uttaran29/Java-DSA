package Strings;

import java.util.*;

public class compare_string {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the first name : ");
        String name1 = sc.nextLine();

        System.out.println("Enter the second name : ");
        String name2 = sc.nextLine();

        if(name1.compareTo(name2) == 0){
            System.out.println("The strings are equal.");
        }
        else{
            System.out.println("The strings are not equal.");
        }

    }
}
