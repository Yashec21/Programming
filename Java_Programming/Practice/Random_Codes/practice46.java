import java.util.*;

class NumberX
{
    public int CountEven(int iNo)
    {
        int iDidit = 0;
        int iCnt = 0;

        while(iNo != 0)
        {
            iDidit = iNo % 10;

            if(iDidit % 2 == 0)
            {
                iCnt++;
            }

            iNo = iNo / 10;
        }

        return iCnt;
    }
}

class practice46
{   
    public static void main ( String A [] )
    {
        Scanner sobj = new Scanner(System.in);

        int iValue = 0;
        int iRet = 0;

        System.out.println("Enter the number :");
        iValue = sobj.nextInt();

        NumberX nobj = new NumberX();

        iRet = nobj.CountEven(iValue);
        System.out.println("Even number is :"+iRet);
    }
}