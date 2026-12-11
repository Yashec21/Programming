// Input : my name is amit
// output : My Name Is Amit

// Input : my NAME is aMiT
// output : My Name Is Amit

import java.util.*;

class program743
{
    public static void main(String A [])
    {
        Scanner sobj = new  Scanner(System.in);

        System.out.println("Enter string :");
        String str = sobj.nextLine();

        str = str.trim();

        str = str.replaceAll("\\s+", " ");

        str = str.toLowerCase();    

        char Arr[] = str.toCharArray();   // to kashyat
        
        if(Arr[0] >= 'a' && Arr[0] <= 'z')
        {
            Arr[0] = (char)(Arr[0] - 32);
        }

        for(int i = 0; i < Arr.length; i++)
        {
            if(Arr[i] == ' ')           // ' ' thia quats is character " " this is string
            {
                if(Arr[i+1] >= 'a' && Arr[i+1] <= 'z')
                {
                    Arr[i + 1] = (char)(Arr[i + 1 ] - 32);
                }
            }
        } 

        String Output = new String(Arr);    //char to string 

        System.out.println("Updated string is :"+Output);
    }
}
