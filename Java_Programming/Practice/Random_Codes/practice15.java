import java.util.*;

class NumberX
{
    void Display(int iNo)
    {
        if(iNo < 0)
        {
            iNo = -iNo;
        }

        if(iNo % 2 == 0)
        {
            System.out.println("This number is even");
        }
        else
        {
            System.out.println("This number is odd");
        }
    }
}

class practice15
{
    public static void main(String A [])
    {
        Scanner sobj = new Scanner(System.in);

        int iValue = 0;

        System.err.println("Enter the number :");
        iValue = sobj.nextInt();

        NumberX nobj = new NumberX();

        nobj.Display(iValue);
    }
}