import java.util.LinkedHashMap;
import java.util.*;
public class frequency_string {
    public static void main(String[] args) {
        //FREQUENCY OF CHARACTER
        // String s="aabccdd";
        // char[] ch=s.toCharArray();
        // Map<Character,Integer> map=new LinkedHashMap<>();
        // for(char x:ch)
        // {
        //     map.put(x, map.getOrDefault(x,0 )+1);
        // }
        // map.forEach((k,v)->{
        //     System.out.println(k+" "+v+" ");
        // });




        //FREQUENCY OF WORDS
        String s="Hi Hi Hello Hello Java Prgm Prgm";
        String[] str=s.split(" ");
        Map<String,Integer> map=new LinkedHashMap<>();
        for(String s1:str)
        {
            map.put(s1, map.getOrDefault(s1, 0)+1);
        }
        map.forEach((k,v)->{
            System.out.println(k+" "+v);
        });
    }
}
