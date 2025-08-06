package OOPS;

class Shape{
    String colour_1;
}

class Circle extends Shape{
    int radius;
    public void printarea(){
        System.out.println("The colour of the circle is -->"+this.colour_1);
        System.out.println("The area of the circle is -->"+3.14*radius*radius);
    }
}

public class inheritance_sample {
 
    public static void main(String args[]){
        Circle c1 = new Circle();

        c1.radius = 4;
        c1.colour_1 = "Orange";

        c1.printarea();
    }
}
