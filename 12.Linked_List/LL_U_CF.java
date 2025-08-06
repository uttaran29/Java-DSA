import java.util.LinkedList;
import java.util.Scanner;

public class LL_U_CF {
    public static  void main(String args[]){
        LinkedList<Integer> list = new LinkedList<Integer>();

        Scanner sc = new Scanner(System.in);

        int ch = 0;
        int num = 0;

        do {
            System.out.println(
                    "\nEnter 1 : To add a number to the first of the linked list.\nEnter 2 : To add a number to the last of the list.\nEnter 3 : To print the list.\nEnter 4 : To delete an element from the first of the list.\nEnter 5 : To delete an element from the last of the list.\nEnter 6 : To get the size of the linkedlist.\nEnter 7 : To  exit.");
            System.out.println("Enter your choice -->");
            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.println("Enter the number to add first in the list -->");
                    num = sc.nextInt();

                    list.addFirst(num);
                    break;
                case 2:
                    System.out.println("Enter the number to add last in the list-->");
                    num = sc.nextInt();

                    list.addLast(num);
                    break;
                case 3:
                    //System.out.println(list);
                    for(int i = 0;i<list.size();i++)
                    {
                        System.out.println(list.get(i));
                    }
                    break;
                case 4:
                    list.removeFirst();
                    break;
                case 5:
                    list.removeLast();
                    break;
                case 6:
                    System.out.println("Size of the linked list is --> "+list.size());
                    break;
                case 7:
                    return;
                default:
                    System.out.println("You have enter wrong choiche.\nPlease enter a valid choice.");
            }

        } while (ch != 7);

    }
}
