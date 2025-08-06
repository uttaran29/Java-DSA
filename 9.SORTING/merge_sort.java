package DSA.SORTING;

import java.util.Scanner;

public class merge_sort {

    public static void inputArr(int[] arr){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the elements of the array-->");
        for(int i =0;i<arr.length;i++){
            System.out.print("Arr["+i+"] = ");
            arr[i] = sc.nextInt();
        }
    }

    public static void PrintArr(int [] arr){
        for(int i = 0;i<arr.length;i++){
            System.out.println("Arr["+i+"] = "+arr[i]);
        }
    }

    public static void sort(int[] arr,int start,int mid,int end){
        int merger[] = new int[end - start+1];

        int idx1 = start;
        int idx2 = mid+1;
        int x = 0;

        while(idx1 <= mid && idx2 <= end){
            if(arr[idx1] <= arr[idx2]){
                merger[x] = arr[idx1];
                x++;
                idx1++;
            }
            else{
                merger[x] = arr[idx2];
                x++;
                idx2++;
            }
        }

        while(idx1 <= mid){
            merger[x] = arr[idx1];
            x++;
            idx1++;

        }
        while(idx2 <= end){
            merger[x] = arr[idx2];
            x++;
            idx2++;
        }

        for(int i =0,j=start;i<merger.length;i++,j++){
            arr[j] = merger[i];
        }
    }

    public static void devide(int [] arr,int start, int end){
        
        if(start >= end){
            return;
        }

        int mid = start + (end-start)/2;

        devide(arr, start, mid);
        devide(arr, mid+1, end);
        sort(arr, start, mid, end);
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the array->");
        int size = sc.nextInt();

        int[] arr = new int[size];

        inputArr(arr);

        System.out.println("Before sorting the array is -->");
        PrintArr(arr);

        devide(arr, 0, size-1);

        System.out.println("After sorting the array is -->");

        PrintArr(arr);
    }
}
