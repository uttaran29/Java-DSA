package Strings;

public class string_builder {
    public static void main(String[] args){
        StringBuilder sb = new StringBuilder("Uttaran");

        System.out.println(sb);

        System.out.println(sb.charAt(3));

        //sb.setCharAt(4, 'P');

        sb.insert(4,'D');

        sb.delete(4, 5);

        System.out.println(sb);

        
    }
}
