import java.util.Arrays;

class Binary
{
    public static void main(String[] args) {
        int no=2021;
        String s=String.valueOf(no);
        char[] ch=s.toCharArray();
        Arrays.sort(ch);
        for(int i=ch.length-1;i>=0;i--)
        {
            System.out.print(ch[i]+" ");
        }
    }
}