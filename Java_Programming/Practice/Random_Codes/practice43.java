import java.util.*;

class NumberX
{
    public int KmtoMeter(int iNo)
    {
        int Meter = 1000;

        return Meter * iNo;
    }
}

class practice43
{
    public static void main(String A []) 
    {
        Scanner sobj = new Scanner(System.in);

        int iValue = 0;
        int iRet = 0;

        System.out.println("Enter distance :");
        iValue = sobj.nextInt();

        NumberX nobj = new  NumberX();

        iRet = nobj.KmtoMeter(iValue);
        System.out.println(iRet);
      
    }
}