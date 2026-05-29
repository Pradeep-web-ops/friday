public class happy_no {
    static int summation(int no)
    {
        int sum=0;
        while(no!=0)
        {
            int rem = no%10;
            sum =sum+(rem*rem);
            no=no/10;
        }
        return sum;
    }

    public static void main(String[] args) {
        int no=7;
        while(no>9)
        {
           no= summation(no);
        }
        if(no==1 || no==7)
        {
            System.out.println("Happy Number");
        }
        else{
            System.out.println("Not a Happy Number");
        }
    }
}
