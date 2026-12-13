import java.util.*;

class NumberX
{
    boolean CheckNumber(int iNo)
    {
        if(iNo % 5 == 0)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}

class practice9
{
    public static void main(String A [] ) 
    {
        Scanner sobj = new Scanner(System.in);
        
        int iValue = 0;
        boolean bRet = false;

        System.out.println("Enter the number :");
        iValue = sobj.nextInt();

        NumberX nobj = new NumberX();

        bRet = nobj.CheckNumber(iValue);

        if(bRet == true)
        {
            System.out.println("This number is divisible by 5");
        }
        else
        {
            System.out.println("This number can not Divisible by 5");
        }

    }
}
