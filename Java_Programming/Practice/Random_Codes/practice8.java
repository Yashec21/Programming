import java.util.*;

class Display
{
    void DisplayNumber(int iNo)
    {
        while(iNo != 0)
        {
            System.out.println(iNo);
            iNo--;
        }
    }
}

class practice8
{
    public static void main(String A [] ) 
    {
        Scanner sobj = new Scanner(System.in);
        
        int iValue = 0;

        System.out.println("Enter the number :");
        iValue = sobj.nextInt();

        Display dobj = new Display();

        dobj.DisplayNumber(iValue);
    }
}
