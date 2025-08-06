package Recurssion.Advanced_Problems;

import java.util.ArrayList;

public class substring {
    public static void PrintSubset(ArrayList<Integer> subset){
        System.out.print("(");
        for(int i =0;i<subset.size();i++){
            System.out.print(subset.get(i)+" ");
        }
        System.out.print(")");
        System.out.println();
    }
    public static void Findsubsets(int n,ArrayList<Integer>subset){
        if(n == 0){
            PrintSubset(subset);
            return;
        }

        subset.add(n);
        Findsubsets(n-1, subset);

        subset.remove(subset.size()-1);
        Findsubsets(n-1, subset);

    }
    public static void main(String[] args){
        int n = 3;
        ArrayList<Integer> subsets = new ArrayList<>();
        Findsubsets(n, subsets);
    }
}
