import java.util.*;

class NumberX
{
    void printEven(int iNo)
    {
        
        if(iNo <= 0)
        {
            return;
        }

        int i = 0;

        if(iNo <= 0)
        {
            return;
        }
        for(i = 1; i <= iNo; i++)
        {
            System.err.println(i*2);
        }
    }
}

class practice16
{
    public static void main(String A [])
    {
        Scanner sobj = new Scanner(System.in);

        int iValue = 0;

        System.err.println("Enter the number :");
        iValue = sobj.nextInt();

        NumberX nobj = new NumberX();

        nobj.printEven(iValue);
        
    }
}