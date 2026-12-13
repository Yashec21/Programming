import java.util.*;

class PatternX
{
    public void Display(int iNo)
    {
        int i = 0;

        if(iNo < 0)
        {
            iNo = -iNo;
        }

        for(i = 1; i <= iNo; i++)
        {
            System.out.print(i + "\t");
        }
    }
}

class practice27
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