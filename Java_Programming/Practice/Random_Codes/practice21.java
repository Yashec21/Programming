import java.util.*;

class NumberX
{
    public int MultFact(int iNo)
    {
        int i = 0;
        int iSum = 1;

        for(i = 1; i <= (iNo / 2); i++)
        {
            if(iNo % i == 0)
            {
                iSum = iSum * i;
            }
        }

        return  iSum;
    }
}

class practice21
{
    public static void main(String A []) 
    {
        Scanner sobj = new Scanner(System.in);

        int iValue = 0;
        int iRet = 0;

        System.out.println("Enter number :");
        iValue = sobj.nextInt();

        NumberX nobj = new NumberX();

        iRet = nobj.MultFact(iValue);
        System.out.println("Multiplacation of all factor is : " + iRet);

    }
}