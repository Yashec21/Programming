import java.util.*;

class NumberX
{
    void Display(int iNo)
    {
        if(iNo < 10)
        {
            System.out.println("Hello...");
        }
        else
        {
            System.out.println("Demo...");
        }
    }
}

class practice13
{
    public static void main(String A [])
    {
        Scanner sobj = new Scanner(System.in);

        int iValue = 0;

        System.out.println("Enter the number :");
        iValue = sobj.nextInt();

        NumberX nobj = new NumberX();

        nobj.Display(iValue);
    }
}