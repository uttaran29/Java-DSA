package DSA.SORTING;

import java.util.*;

public class QuickSort {
    public static void InputArr(int [] arr){
        Scanner sc = new Scanner(System.in);
        for(int i = 0;i<arr.length;i++){
            System.out.print("Arr["+i+"] = ");
            arr[i] = sc.nextInt();
        }
    }
    public static void PrintArr(int [] arr){
        for(int i =0;i<arr.length;i++){
            System.out.println("Arr["+i+"] = "+arr[i]);
        }
    }
    public static int partition(int [] arr,int low,int high){
        int pivot = arr[high];
        int i = low-1;

        for(int j = low;j<high;j++){
            if(arr[j] < pivot){
                i++;
                //swap
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

            }
        }
        i++;
        int temp = arr[i];
        arr[i] = pivot;
        arr[high] = temp;
        return i;
    }
    public static void quickSort(int [] arr,int low,int high){
        if(low<high){
            int pidx = partition(arr,low,high);

            quickSort(arr, low, pidx-1);
            quickSort(arr, pidx+1, high);
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the array-->");
        int size = sc.nextInt();

        int [] arr = new int [size];

        System.out.println("Enter the elements of the array-->");

        InputArr(arr);

        System.out.println("Before sorting the array is -->");

        PrintArr(arr);

        quickSort(arr, 0, arr.length-1);

        System.out.println("After sorting the array is -->");

        PrintArr(arr);
    }
}
