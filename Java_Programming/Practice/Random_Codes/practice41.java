import java.util.*;

class NumberX
{
    public double CircleArea(float fRadius)
    {
        float PI = 3.14f;
        float Area = 0.0f;

        Area = PI * fRadius * fRadius;

        return Area;
    }
}

class practice41
{
    public static void main(String A []) 
    {
        Scanner sobj = new Scanner(System.in);

        float fValue = 0;
        double dRet = 0;

        System.out.println("Enter the number :");
        fValue = sobj.nextFloat();

        NumberX nobj = new  NumberX();

        dRet = nobj.CircleArea(fValue);
        System.out.println(dRet);
      
    }
}