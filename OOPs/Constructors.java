package OOPs;

public class Constructors {

    public class Student{
        String name;
        int marks;

        Student(String name,int marks){
            this.name = name;
            this.marks = marks;
        }
        Student(int marks,String name){
            this.name = name;
            this.marks = marks;
        }

    }

    public static void main(String[] args) {
        // Student rahul = rahul.new Student("rahul",20);
    }
}