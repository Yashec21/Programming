import java.util.*;

class NumberX
{
    public int SumNonFact(int iNo)
    {
        int iCnt = 0;
        int iSum = 0;

        for(iCnt = 1; iCnt < iNo; iCnt++)
        {
            if(iNo % iCnt != 0)
            {
                iSum = iSum + iCnt;
            }
        }

        return  iSum;
    }
}

class practice24
{
    public static void main(String A []) 
    {
        Scanner sobj = new Scanner(System.in);

        int iValue = 0;
        int iRet = 0;

        System.out.println("Enter number :");
        iValue = sobj.nextInt();

        NumberX nobj = new NumberX();

        iRet = nobj.SumNonFact(iValue);
        System.out.println("Summation of nonFact is :"+iRet);
    }
}