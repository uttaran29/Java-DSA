package Arrays;

import java.util.Scanner;

public class array_input {
    public static void main(String [] args){
        System.out.println("Enter the size of the array : ");
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.println("Enter the elements of the array-->");

        for(int i = 0;i<size;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("The array is -->");
        for(int i = 0;i<size;i++){
            System.out.println(arr[i]);
        }
    }
}
