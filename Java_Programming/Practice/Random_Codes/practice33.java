import java.util.*;

class NumberX
{
    public int  Factorial(int iNo)
    {
        int iCnt = 0;
        int iMult = 1;

        if(iNo < 0)
        {
            iNo = -iNo;
        }

        for(iCnt = 1; iCnt <= iNo; iCnt++)
        {
            iMult = iMult * iCnt;
        }

        return  iMult;
    }
}

class practice33
{
    public static void main(String A []) 
    {
        Scanner sobj = new Scanner(System.in);

        int iValue = 0;
        int iRet = 0;

        System.out.println("Enter the number :");
        iValue = sobj.nextInt();

        NumberX nobj = new  NumberX();

        iRet = nobj.Factorial(iValue);
        System.out.println(iRet);
    }
}