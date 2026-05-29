class Bank extends Exception{
    private String msg;
    Bank(String msg)
    {
        this.msg=msg;
    }
    public String getMsg()
    {
        return msg;
    }
}

class Account{
    static int amt=1000;
    static void withDraw(int usrAmt) throws Bank
    {
        if(usrAmt<amt)
        {
            System.out.println("happy Transaction");
        }
        else
        {
            throw new Bank("Invalid");
        }
    }
}
class customer
{
    public static void main(String[] args) {
        try{
            Account.withDraw(900);
        }catch(Bank b){
            System.out.println(b.getMsg());
        }
    }
}