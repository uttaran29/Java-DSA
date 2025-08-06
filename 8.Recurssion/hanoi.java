package Recurssion;

public class hanoi {
    public static void TowerOfHanoi(int n,String src,String helper ,String des){
        if(n == 1){
            System.out.println("Transfer disk "+n +" from "+ src + " to "+ des);
            return;
        }
        TowerOfHanoi(n-1, src, helper, des);
        System.out.println("Transfer disk "+ n +" from "+ src + " to "+ des);
        TowerOfHanoi(n-1, helper,src, des);
    }
    public static void main(String[] args){
        int n = 5;
        TowerOfHanoi(n,"S", "H","D");
    }
}
