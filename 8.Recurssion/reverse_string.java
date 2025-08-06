package Recurssion;

import java.util.Scanner;

public class reverse_string {
    public static void revStr(String s,int index){
        if(index == 0){
            System.out.print(s.charAt(index));
            return;
        }
        //revStr(s, index);
        System.out.print(s.charAt(index));
        revStr(s, index-1);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string: ");
        String str = sc.nextLine();

        System.out.println("After reversing the string -->");
        
        revStr(str,str.length()-1);
        
        System.err.println();

    }
}
