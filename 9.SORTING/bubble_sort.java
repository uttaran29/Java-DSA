package DSA.SORTING;

import java.util.Scanner;

public class bubble_sort {
    public static void PrintArray(int arr[]){
        for(int i = 0;i<arr.length;i++){
            System.out.println("Arr["+i+"] = "+arr[i]);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the array : ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.println("Enter the elements of the array-->");

        for(int i = 0;i<size;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Before sorting the array is -->");
        PrintArray(arr);

        for(int i = 0;i<arr.length-1;i++){
            for(int j = 0;j<arr.length-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }

        System.out.println("After sorting the array is -->");
        PrintArray(arr);
    }
}
