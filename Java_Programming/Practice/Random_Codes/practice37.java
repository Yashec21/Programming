import java.util.*;

class NumberX
{
    public int DollarToINR(int iNo)
    {
        if(iNo < 0)
        {
            iNo = -iNo;
        }

        int iMult = 1;

        iMult = iNo * 70;

        return  iMult;
    }
}

class practice37
{
    public static void main(String A []) 
    {
        Scanner sobj = new Scanner(System.in);

        int iValue = 0;
        int iRet = 0;

        System.out.println("Enter the number :");
        iValue = sobj.nextInt();

        NumberX nobj = new  NumberX();

        iRet = nobj.DollarToINR(iValue);
        System.out.println(iRet);
      
    }
}