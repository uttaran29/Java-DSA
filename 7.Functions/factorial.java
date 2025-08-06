package Functions;

import java.util.*;

public class factorial {
    public static int fact(int a){
        if(a == 1 || a == 0){
            return 1;
        }
        else{
            return a*fact(a-1);
        }
    }
    public static void main(String [] args){
        System.out.println("Enter the number : ");

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        System.out.println("The facorial of the number is : "+fact(a));
    }
}
