import java.util.*;

class NumberX
{
    void Display(int iNo)
    {
        int iCnt = 0;

        for(iCnt = 0; iCnt <= iNo;iCnt++)
        {
            System.out.println("*");
        }
    }
}

class practice11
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