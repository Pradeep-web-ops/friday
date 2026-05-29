import java.util.Arrays;

public class file {
    public static void main(String[] args) {
        String[] s={"File_1", "File_3","File_2"};
        int max=0;
        for(int i=0;i<s.length;i++)
        {

            String str=s[i];
            str=str.replaceAll("[^0-9]", ""); 
            int num = Integer.parseInt(str);       
            // System.out.println(num);
            if(num>max)
                {
                    max=num;
                }  
        }
        System.out.println(max);
    }
}



