import java.util.*;

class NumberX
{
    void FactRev(int iNo)
    {
        int iCnt = iNo;

        while(iCnt != 0)
        {
            if(iNo % iCnt == 0)
            {
                System.out.println(iCnt);
            }
            iCnt--;
        }
    }
}

class practice22
{
    public static void main(String A []) 
    {
        Scanner sobj = new Scanner(System.in);

        int iValue = 0;

        System.out.println("Enter number :");
        iValue = sobj.nextInt();

        NumberX nobj = new NumberX();

        nobj.FactRev(iValue);
        
    }
}