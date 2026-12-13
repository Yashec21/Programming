import java.util.*;

class NumberX
{
    public void TableRev(int iNo)
    {
        int iCnt = 0;
        int iMult = 0;

        if(iNo < 0)
        {
            iNo = -iNo;
        }

        for(iCnt = 10; iCnt >= 1; iCnt--)
        {
            iMult = iNo * iCnt;
            System.out.println(iMult);
        }
    }
}

class practice35
{
    public static void main(String A []) 
    {
        Scanner sobj = new Scanner(System.in);

        int iValue = 0;

        System.out.println("Enter the number :");
        iValue = sobj.nextInt();

        NumberX nobj = new  NumberX();

        nobj.TableRev(iValue);
      
    }
}