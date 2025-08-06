package ArrayList;

import java.util.ArrayList;
import java.util.Collections;

public class Array_List_1 {
    public static void main(String[] args){
        ArrayList<Integer>List_1 = new ArrayList<Integer>();
        ArrayList<Float>List_2 = new ArrayList<>();
        
        //Add item in the list
        List_1.add(5);
        List_1.add(1);
        List_1.add(11);
        List_1.add(10);
        List_1.add(3);

        //Printing the list
        System.out.println(List_1);

        //Get a specific element

       System.out.println(List_1.get(3));

       // Add an element at a specific position

       List_1.add(3, 51);

       System.out.println(List_1);

       //Delete an element

       List_1.remove(2);

       System.out.println(List_1);

       //Size of a arraylist

       System.out.println(List_1.size());

       // Loop of an arrayList

       for(int i = 0;i<List_1.size();i++){
        System.out.println("The "+(i+1)+" element of the arraylist -->"+List_1.get(i));
       }

       // Sorting of an arrayList

       Collections.sort(List_1);

       System.out.println(List_1);


    }
}
