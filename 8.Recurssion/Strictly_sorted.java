package Recurssion;

import java.util.Scanner;

public class Strictly_sorted {
    public static boolean isSorted(int arr[],int index){
        if(index == arr.length-1){
            return true;
        }
        if(arr[index] < arr[index+1]){
            return isSorted(arr, index+1);
        }
        else{
            return false;
        }
    }
    public static void main(String [] args){
        System.out.println("Enter the size of the array : ");
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.println("Enter the elements of the array-->");

        for(int i = 0;i<size;i++){
            arr[i] = sc.nextInt();
        }

        if(isSorted(arr, 0) == true){
            System.out.println("The array is strictly sorted.");
        }
        else{
            System.out.println("The array is not strictly sorted.");
        }
    }
}
