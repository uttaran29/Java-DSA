package OOPS;

class Student{
    String name;
    int rollnumber;
    int age;

    public void printInfo(){
        System.out.println("Name of the student--> "+this.name+".");
        System.out.println("Roll Number of the student--> "+this.rollnumber+".");
        System.out.println("Age of the student--> "+this.age+".");
    }

   /*  Student(String name,int rollnumber,int age){
        this.name = name;
        this.rollnumber = rollnumber;
        this.age = 19;
    }*/

    Student(){

    }

    Student(Student s2){
        this.name = s2.name;
        this.rollnumber = s2.rollnumber;
        this.age = s2.age;
    }

}

public class constructers {
    public static void main(String args[]){
        Student s1 = new Student();

        s1.name = "Uttaran Sarkar";
        s1.rollnumber = 22051950;
        s1.age = 19;


        Student s2 = new Student(s1);

        s1.printInfo();
        s2.printInfo();
    }
}
