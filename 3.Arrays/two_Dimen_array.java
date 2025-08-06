package Arrays;

import java.util.Scanner;

public class two_Dimen_array {
    public static void main(String [] args){

        System.out.println("Enter the number of rows : ");

        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();

        System.out.println("Enter the numbber of the colums : ");
        int colum = sc.nextInt();

        int [][] arr = new int[row][colum];

        //outer loop 
        for(int i = 0;i<row;i++){
            for(int j = 0;j<colum;j++){
                arr[i][j] = sc.nextInt();
            }
        }

        System.out.println("The array is -->");

        for(int i = 0;i<row;i++){
            for(int j = 0;j<colum;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
