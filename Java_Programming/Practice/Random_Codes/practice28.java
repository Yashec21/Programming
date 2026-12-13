import java.util.*;

class PatternX
{
    public void Display(int iNo)
    {
        if(iNo < 0)
        {
            iNo = -iNo;
        }

        int i = -iNo;

        for( ; i <= iNo; i++)
        {
            System.out.print(i+"\t");
        }
    }
}

class practice28
{
    public static void main(String A []) 
    {
        Scanner sobj = new Scanner(System.in);

        int iValue = 0;

        System.out.println("Enter number :");
        iValue = sobj.nextInt();

        PatternX pobj = new PatternX();

        pobj.Display(iValue);
    }
}