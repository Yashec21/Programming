import java.util.*;

class NumberX
{
    public int OddFactorial(int iNo)
    {
        int iCnt = 0;
        int iMult = 1;

        if(iNo < 0)
        {
            iNo = -iNo;
        }

        for(iCnt = 1; iCnt <= iNo; iCnt++)
        {
            if(iCnt % 2 != 0)
            {
                iMult = iMult * iCnt;
            }
        }

        return iMult;
    }
}

class practice39
{
    public static void main(String A []) 
    {
        Scanner sobj = new Scanner(System.in);

        int iValue = 0;
        int iRet = 0;

        System.out.println("Enter the number :");
        iValue = sobj.nextInt();

        NumberX nobj = new  NumberX();

        iRet = nobj.OddFactorial(iValue);
        System.out.println(iRet);
      
    }
}