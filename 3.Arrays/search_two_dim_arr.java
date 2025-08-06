package Arrays;

import java.util.Scanner;

public class search_two_dim_arr {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the row : ");
        int row = sc.nextInt();

        System.out.println("Enter the size of the coloum : ");
        int coloum = sc.nextInt();

        int[][] arr = new int[row][coloum];

        System.out.println("Enter the elements of the array : ");

        for(int i = 0;i<row;i++){
            for(int j = 0;j<coloum;j++){
                arr[i][j] = sc.nextInt();
            }
        }

        System.out.println("The array is -->");

        for(int i = 0;i<row;i++){
            for(int j = 0;j<coloum;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

        System.out.println("Enter the element to search: " );
        int ele = sc.nextInt();

        

        for(int i = 0;i<row;i++){
            for(int j = 0;j<coloum;j++){
                if(arr[i][j] == ele){
                    System.out.println(ele+" is present in "+i+"th row and in "+j+"th coloum.");
                }
            }
        }

    }
}
