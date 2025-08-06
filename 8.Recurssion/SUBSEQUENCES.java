package Recurssion;

import java.util.Scanner;

public class SUBSEQUENCES {
    public static void subseq(String str,int idx, String newstring){
        if(idx == str.length()){
            System.out.println(newstring);
            return;
        }
        
        char currChar = str.charAt(idx);

        subseq(str, idx+1, newstring+currChar);

        subseq(str, idx+1, newstring);
    }
    public static void main(String [] args){
        
        System.out.println("Enter the string-->");
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        System.out.println("The subsequent of the string is -->");

        subseq(str,0, "");
    }
}
