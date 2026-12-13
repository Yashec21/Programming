import java.util.*;

class practice7
{

    public static int Divide(int iNo1, int iNo2)
    {
        int iAns = 0;

        if(iNo2 == 0)
        {
            return  -1;
        }

        iAns = iNo1 / iNo2;

        return iAns;
    }
    public static void main(String[] args)
    {
        Scanner sobj = new Scanner(System.in);

        int iValue1 = 0, iValue2 = 0;
        int iRet = 0;

        System.out.println("Enter First number :");
        iValue1 = sobj.nextInt();

        System.out.println("Enter second number :");
        iValue2 = sobj.nextInt();

        iRet = Divide(iValue1, iValue2);

        System.out.println("Answer is :"+iRet);

    }
    
}
