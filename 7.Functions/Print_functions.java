package Functions;

import java.util.*;

public class Print_functions {
    public static void PrintName(String name){
        System.out.print("Your name is : ");
        System.out.println(name);
        return;
    }
    public static void main(String [] args){

        System.out.println("Enter your name:");
        Scanner sc = new Scanner(System.in);
        String name = sc.next();

        PrintName(name);
    }
}
