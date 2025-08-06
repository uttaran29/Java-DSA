package Arrays;

import java.util.Scanner;

public class search_array {
    public static void main(String [] args){
        System.out.println("Enter the size of the array : ");

        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.println("Enter the elements of the array-->");

        for(int i = 0;i<size;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the element to search in the array : ");
        int ele = sc.nextInt();

        for(int j=0;j<size;j++){
            if(arr[j] == ele){
                System.out.println("The index of the element is : "+j);
            }
        }
    }
}
