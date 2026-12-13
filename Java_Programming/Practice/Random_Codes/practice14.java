import java.util.*;

class NumberX
{
    void Display(int iNo1, int iNo2)
    {
        int iCnt = 0;

        for(iCnt = 1; iCnt <= iNo2;iCnt++)
        {
            System.err.println(iNo1);
        }
    }
}

class practice14
{
    public static void main(String A [])
    {
        Scanner sobj = new Scanner(System.in);

        int iValue1 = 0,iValue2 = 0;

        System.out.println("Enter first number :");
        iValue1 = sobj.nextInt();

        System.out.println("Enter second number :");
        iValue2 = sobj.nextInt();


        NumberX nobj = new NumberX();

        nobj.Display(iValue1,iValue2);
    }
}