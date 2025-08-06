package Recurssion.Advanced_Problems;

public class paths_2D_Array {
    public static int count(int i,int j,int n, int m){
        
        if(i == n || j == m){
            return 0;
        }
        if(i == n-1 && j == n-1){
            return 1;
        }

        int downpaths = count(i+1, j, n, m);
        
        int rightpaths = count(i, j+1, n, m);
        
        return downpaths+rightpaths;
    }
    public static void main(String[] args){
        int n = 3,m=3;

        int totalPaths = count(0, 0, n, m);

        System.out.println(totalPaths);

    }
}
