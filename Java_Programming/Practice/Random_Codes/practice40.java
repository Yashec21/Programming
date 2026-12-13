import java.util.*;

class NumberX
{
    public int FactorialDiff(int iNo)
    {
        int iCnt = 0;
        int iOdd = 1;
        int iEven = 1;

        if(iNo < 0)
        {
            iNo = -iNo;
        }

        for(iCnt = 1; iCnt <= iNo; iCnt++)
        {
            if(iCnt % 2 != 0)
            {
                iOdd = iOdd * iCnt;
            }
            else
            {
                iEven = iEven * iCnt;
            }
        }

        return iEven-iOdd;
    }
}

class practice40
{
    public static void main(String A []) 
    {
        Scanner sobj = new Scanner(System.in);

        int iValue = 0;
        int iRet = 0;

        System.out.println("Enter the number :");
        iValue = sobj.nextInt();

        NumberX nobj = new  NumberX();

        iRet = nobj.FactorialDiff(iValue);
        System.out.println(iRet);
      
    }
}