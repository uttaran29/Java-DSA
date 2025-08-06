package Recurssion.Advanced_Problems;

public class back_track_permotation {
    public static void PrintPermutation(String str, String perm, int idx){
        if(str.length() == 0){
            System.out.println(perm);
            return;
        }
        for(int i =0;i<str.length();i++){
            char currChar = str.charAt(i);
            String newstr = str.substring(0, i) + str.substring(i+1);
            PrintPermutation(str, perm +currChar, idx+1);
        }
    }
    public static void main(String[] args){
        String str = "ABC";

        PrintPermutation(str, "", 0);

    }
}

