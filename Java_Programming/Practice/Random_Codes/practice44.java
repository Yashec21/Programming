import java.util.*;

class Temperature
{
    public double FhtoCs(float fTemp)
    {
        double cTemp = 0;

        cTemp = (fTemp - 32) * (5.0 / 9.0);

        return cTemp;
    }
}

class program44
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        float fValue = 0;
        double dRet = 0;

        System.out.println("Enter temperature in Fahrenheit : ");
        fValue = sobj.nextFloat();

        Temperature tobj = new Temperature();

        dRet = tobj.FhtoCs(fValue);

        System.out.println("Temperature in Celsius is : " + dRet);

        sobj.close();
    }
}