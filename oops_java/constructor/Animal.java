
        // CONSTRUCTOR PROGRAM❤️❤️❤️
// package oops_java.constructor;
// public class Student {
//     String s_name;
//     int s_id;
//     int s_age;
//     Student(String s_name,int s_id,int s_age)
//     {
//         this.s_name=s_name;
//         this.s_id=s_id;
//         this.s_age=s_age;
//     }
//     public static void main(String[] args) {
//         Student s1=new Student("Pradeep", 101, 21);
//         System.out.println(s1.s_name);
//     }
    
// }



        //CONSTRUCTOR OVERLOADING❤️❤️❤️
// package oops_java.constructor;
// public class Student {
//     String s_name;
//     int s_id;
//     double s_sal;
//     Student(String s_name)
//     {
//         this.s_name=s_name;
//     }
//     Student(int s_id)
//     {
//         this.s_id=s_id;
//     }
//     Student(String s_name, double s_sal,int s_id)
//     {
//         this.s_name=s_name;
//         this.s_sal=s_sal;
//         this.s_id=s_id;
//     }
//     void display()
//     {
//         System.out.println("Name : "+s_name);
//         System.out.println("Salary : "+s_sal);
//         System.out.println("ID : "+s_id);
//     }

//     public static void main(String[] args) {
//     Student s1=new Student("Pradeep_AILI",9900.00,101);
//     s1.display();
//     }
// }





//CONSTRUCTOR CHAINING❤️❤️❤️❤️
        //(this() => calling statement)
// package oops_java.constructor;
// public class Student {
//     String name;
//     int id;
//     double sal;
//     Student()
//     {
//         this("Pradeep",101);
//         System.out.println("Defualt constructor");
//     }
//     Student(String name,int id)
//     {
//         this.name=name;
//         this.id=id;

//         System.out.println("Name : "+name);
//         System.out.println("id :" +id);
//     }
//     public static void main(String[] args) {
//         Student s1=new Student();
//     }
// }


//COSNTRUCTOR CHANING❤️❤️❤️
//  (super()  => calling statements)
// package oops_java.constructor;
// public class Animal {
//         String name;
//         String color;
//     Animal(String name,String color)
//     {
//         this.name=name;
//         this.color=color;
//         System.out.println("Dog Name is : "+name);
//         System.out.println("Dog color is : "+color);
//         System.out.println("Animal constructor");
//     }
// }

// class Dog extends Animal{
//         Dog()
//         {
//                 super("pinky","red");
//                 System.out.println("Dog Constructor");

//         }
// }
// class Mainclass{
//         public static void main(String[] args) {
//                 Dog d=new Dog();
//         }
// }






