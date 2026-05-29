public class fibonacci {
    public static void main(String[] args) {
        int range=5;
        int fib1=0, fib2=1;
        System.out.print(fib1+" "+fib2+" ");
        for(int i=2;i<=range;i++)
        {
            int fib3=fib1+fib2;
            System.out.print(fib3+" ");
            fib2=fib3;
            fib1=fib2;
        }
    }
}
