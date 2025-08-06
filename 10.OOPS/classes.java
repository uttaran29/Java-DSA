package OOPS;

class Pen{
    String colour;
    String type;


    //Functions inside a class are called methods
    public void write(){
        System.out.println("I am Noob.");
    }

    public void printColour(){
        System.out.println("The colour of the pen is --> "+this.colour);
    }

    public void printType(){
        System.out.println("The type of the pen is -->"+this.type);
    }
}

public class classes {
    public static void main(String args[]){
        Pen P1 = new Pen();
        P1.colour = "Orange";
        P1.type = "Gel";
        
        P1.write();
        P1.printColour();
        P1.printType();

        Pen P2 = new Pen();
        P2.colour = "Blue";
        P2.type = "Ball";

        P2.printColour();
        P2.printType();
    }
}
