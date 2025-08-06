package Recurssion.Advanced_Problems;

import java.util.Scanner;;

public class permutations_letter {
    public static void printprem(String str, String permutation){

        if(str.length() == 0){
            System.out.println(permutation);
            return;
        }

        for(int i = 0;i< str.length();i++){
            char currChar = str.charAt(i);
            String newStr = str.substring(0, i)+str.substring(i+1);
            printprem(newStr, permutation+currChar);

        }
    }
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the string-->");
        String str = sc.nextLine();

        printprem(str, "");
    }
}
