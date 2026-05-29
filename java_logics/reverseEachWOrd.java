public class reverseEachWOrd {
    
    //REVERSE EACH WORDS IN A GIVEN SENTENCE

    static void reverse(String str)
    {
        // int i=0,j=str.length()-1;
        char[] ch=str.toCharArray();
        int i=0,j=ch.length-1;
        while (i<j) {
            char temp=ch[i];
            ch[i]=ch[j];
            ch[j]=temp;
            i++;
            j--;
        }
        System.out.print(new String(ch)+" ");
    }
    public static void main(String[] args) {
        String str="Hello Java Program";
        String[] s1=str.split(" ");
        for(String s2:s1)
        {
            reverse(s2);
        }
    }
}
