// package oops_java.constructor;

public class const_overloading {
    String name;
    int id;
    const_overloading(int id)
    {
        this.id=id;
    }
    const_overloading(int id,String name)
    {
        this.id=id;
        this.name=name;
    }
    void display()
    {
        System.out.println("Name : "+name);
        System.out.println("Id : "+id);
    }
    public static void main(String[] args) {
        const_overloading c1=new const_overloading(101);
        c1.display();
    }
}
