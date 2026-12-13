import java.util.*;

class NumberX
{
    public int MultiDigits(int iNo)
    {
        int iDidit = 0;
        int iMult = 1;

        while(iNo != 0)
        {
           iDidit = iNo % 10;

            if(iDidit != 0)
            {
                iMult = iDidit * iMult;
            }
           
            iNo = iNo / 10;
        }

        return iMult;
    }
}

class practice49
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
        System.out.println("Multiple number is :"+iRet);
    }
}