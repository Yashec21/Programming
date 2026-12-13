import java.util.*;

class NumberX
{
    public double RectArea(float fWidth, float fHeight)
    {
        float Area = fWidth * fHeight;

        return Area;
    }
}

class practice42
{
    public static void main(String A []) 
    {
        Scanner sobj = new Scanner(System.in);

        float fValue1 = 0.0f, fValue2 = 0.0f;
        double dRet = 0;

        System.out.println("Enter first number :");
        fValue1 = sobj.nextFloat();

        System.out.println("Enter second number :");
        fValue2 = sobj.nextFloat();

        NumberX nobj = new  NumberX();

        dRet = nobj.RectArea(fValue1,fValue2);
        System.out.println(dRet);
      
    }
}