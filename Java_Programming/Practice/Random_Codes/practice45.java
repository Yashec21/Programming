import java.util.*;

class Area
{
    public double SquareMeter(float fSquareFeet)
    {
        double dSquareMeter = 0;

        dSquareMeter = fSquareFeet * 0.0929;

        return dSquareMeter;
    }
}

class program45
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        float fValue = 0;
        double dRet = 0;

        System.out.println("Enter area in square feet :");
        fValue = sobj.nextFloat();

        Area aobj = new Area();

        dRet = aobj.SquareMeter(fValue);

        System.out.printf("Area in square meter is : %.6f", dRet);

        sobj.close();
    }
}