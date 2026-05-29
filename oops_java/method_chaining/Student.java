package oops_java.method_chaining;

public class Student {
    Student study()
    {
        System.out.println("Student Studying");
        return this;
    }
    Student writting()
    {
        System.out.println("Studeny Writing");
        return this;
    }
    public static void main(String[] args) {
        Student s=new Student();
        s.study().writting();
    }
}
