class Sample
{
    public static void main(String[] args) {
        int no=153;
        int n=no;
        int sum=0;
        int count=0;
        int copy=no;
        while(no!=0)
        {
            count++;
            no=no/10;
        }
        while(n!=0)
        {
            int rem=n%10;
            sum=sum+(int)Math.pow(rem, count);
            n=n/10;
        }
        if(copy==sum)
        {
            System.out.println("Amstrong Number....");
        }
        else{
            System.out.println("NOt Amstrong number");
        }

    }
}