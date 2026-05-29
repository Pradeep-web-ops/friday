class Prime_number
{
    public static void main(String[] args) {
        int no=13;
        boolean f = true;
        if(no<=1)
        {
            f=false;
        }
        else
        {
            for(int i=2;i<=Math.sqrt(no);i++)
            {
                if(no%i==0)
                {
                    f=false;
                    break;
                }
            }
        }
        if(f)
        {
            System.out.println("Prime Number");
        }
        else{
            System.out.println("Not a Prime Number");
        }





                    //PRINT ALL THE PRIME NUMBER IN THE GIVEN NUMBER
        // int range=10;
        // int a=1;
        // for(int i=a;i<=range;i++)
        // {
        //     int no=i;
        //     boolean f=true;
        //     if(no<=1)
        //     {
        //         f=false;
        //     }
        //     else{
        //         for(int j=2;j<=Math.sqrt(no);j++)
        //         {
        //             if(no%j==0)
        //             {
        //                 f=false;
        //                 break;
        //             }
        //         }
        //     }
        //     if(f)
        //     {
        //         System.out.print(no+" ");
        //     }
        // }
    }
}