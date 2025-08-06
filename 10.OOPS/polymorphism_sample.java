package OOPS;

class Stud{
    String name;
    int roll;

    public void printInfo(String name){
        System.out.println("Name of the student -->"+name+" .");
    }
    public void printInfo(int roll){
        System.out.println("Roll number of the student -->"+roll+" .");
    }
    public void printInfo(String name,int roll){
        System.out.println("Name of the student -->"+name+" .");
        System.out.println("Roll number of the student -->"+roll+" .");
    }
}

public class polymorphism_sample {
    public static void main(String args[]){
        Stud s1 = new Stud();
        s1.name = "Uttaran Sarkar";
        s1.roll = 22052950;

        s1.printInfo(s1.name);
        s1.printInfo(s1.roll);
        s1.printInfo(s1.name, s1.roll);
    }
}
