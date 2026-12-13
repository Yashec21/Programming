import java.util.*;

class NumberX
{
    public int MultiDigits(int iNo)
    {
        int iDidit = 0;
        int iEven = 0;
        int iOdd = 0;

        while(iNo != 0)
        {
           iDidit = iNo % 10;

            if(iDidit % 2 == 0)
            {
                iEven = iDidit + iEven;
            }
            else
            {
                iOdd = iDidit + iOdd;
            }
           
            iNo = iNo / 10;
        }

        return iEven - iOdd;
    }
}

class practice50
{   
    public static void main ( String A [] )
    {
        Scanner sobj = new Scanner(System.in);

        int iValue = 0;
        int iRet = 0;

        System.out.println("Enter the number :");
        iValue = sobj.nextInt();

        NumberX nobj = new NumberX();

        iRet = nobj.MultiDigits(iValue);
        System.out.println("Differenc is :"+iRet);
    }
}