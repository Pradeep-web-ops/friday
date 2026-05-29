public class Simple_java_prgm {
    public static void main(String[] args) {
        //CONVERT UPPERCASE TO LOWERCASE❤️❤️❤️❤️
        //INPUT : a  OUTPUT : A
        // char ch='a';
        // ch=(char)(ch-32);
        // System.out.println(ch);




        //PRINT THIRD LAST CONSONANT IN STRING❤️❤️❤️❤️
        //INPUT:acdfguihj       output:g
        //INPUT:hijk        ouput:h
        // String s = "acdfguihj";
        // int count = 0;
        // for(int i = s.length() - 1; i >= 0; i--)
        // {
        //     char ch = s.charAt(i);
        //     // check consonant
        //     if(ch!='a' && ch!='e' && ch!='i' && ch!='o' && ch!='u' &&
        //        ch!='A' && ch!='E' && ch!='I' && ch!='O' && ch!='U')
        //     {
        //         count++;
        //         if(count == 3)
        //         {
        //             System.out.println(ch);
        //             break;
        //         }
        //     }
        // }


        //3. rock paper scissors❤️❤️❤️❤️
        //INPUT:rock   output:paper
        //input:scissors   output:rock
        // String s="scissors";
        // if(s.equals("rock"))
        // {
        //     System.out.println("paper");
        // }
        // else if(s.equals("paper"))
        // {
        //     System.out.println("Scissors");
        // }
        // else if(s.equals("scissors"))
        // {
        //     System.out.println("rock");
        // }
        // else{
        //     System.out.println("Invalid input");
        // }



        //4. print even odd
        //input:[2,3,4]     output:EvenOddEven
        //input:[2,2,2]     output:EvenEvenEven
        // int[] a={2,2,4};
        // for(int i=0;i<a.length;i++)
        // {
        //     if(a[i]%2==0)
        //     {
        //         System.out.print("Even");
        //     }
        //     else{
        //         System.out.print("Odd");
        //     }
        // }


        //Sum is equal to 18 
        //input:{11,1,2,8,10,11,15,7}   output:{10,8}
        //input:{20,16,2,1,5}           output:{16,2}
        // int[] a = {11,1,2,8,10,11,15,7};
        // int sum = 18;
        // for(int i = 0; i < a.length; i++)
        // {
        //     for(int j = i + 1; j < a.length; j++)
        //     {
        //         if(a[i] + a[j] == sum)
        //         {
        //             System.out.print(a[i]+" "+a[j]);
        //             return;
        //         }
        //     }
        // }


        

        //reverse an array and print sum of even position ❤️❤️❤️
        //input:{10,20,30,40,50,60} output:120 and {60,50,40,30,20,10}
        // int[] a={10,20,30,40,50,60};
        // int[] a={21,24,67,13,24,27};
        // int temp[]=new int[a.length];
        // int j=0;
        // int sum=0;
        // for(int i=0;i<a.length;i++)
        // {
        //     if(i%2!=0)
        //     {
        //         sum=sum+a[i];
        //     }
        // }
        // System.out.println("The sum of even position is : "+sum);
        // for(int i=a.length-1;i>=0;i--)
        // {
        //     temp[j++]=a[i];
        // }
        // for(int i=0;i<temp.length;i++)
        // {
        //     System.out.print(temp[i]+" ");
        // }



        //count lowercase character and print ❤️❤️❤️
        //input:LOwer Case          output:6
        //input:Hi Hello            output:5
        // String s="Hi Hello";
        // String lower=s.replaceAll("[^a-z]", "");
        // System.out.println("The lowercase in the given string : "+lower);
        // System.out.println("Count of lowercase : "+lower.length());


        String str="hello";
        char[] ch=str.toCharArray();
        int i=0,j=ch.length-1;
        while (i<j) {
            char temp=ch[i];
            ch[i]=ch[j];
            ch[j]=temp;
            i++;j--;
        }
        System.out.println(new String(ch));
    }
}
