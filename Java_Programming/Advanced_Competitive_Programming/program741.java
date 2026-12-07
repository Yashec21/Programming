// Input : my name is amit
// output : My Name Is Amit

// Input : my NAME is aMiT
// output : My Name Is Amit

import java.util.*;

class program741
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

        for(int i = 0; i < Arr.length; i++)
        {
            System.out.println(Arr[i]);
        } 
    }
}
