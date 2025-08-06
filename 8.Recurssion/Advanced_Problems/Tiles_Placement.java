package Recurssion.Advanced_Problems;

public class Tiles_Placement {
    public static int placeTiles(int n,int m){
        if(n == m){
            return 2;
        }
        if(n<m){
            return 1;
        }

        int verticaltiles = placeTiles(n-m, m);

        int horizontalTiles = placeTiles(n-1, m);

        return verticaltiles+horizontalTiles;

    }
    public static void main(String[] args){
        int n = 10;
        int m = 1;

        System.out.println("The total ways to place the tiles are --> "+placeTiles(n, m)+".");

    }
}
