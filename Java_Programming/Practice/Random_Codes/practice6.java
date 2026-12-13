import java.lang.*;
import java.util.Scanner;

class practice6
{

    float AdditionOfTwoNumber(float fNo1, float fNo2)
    {
        float fAns ;

        fAns = fNo1 + fNo2;

        return fAns;
    }

    public static void main(String[] args) 
    {
        Scanner sobj = new Scanner(System.in);

        float fValue1 = 0;
        float fValue2 = 0;
        float fResult = 0;

        System.out.println("Enter first number:");
        fValue1 = sobj.nextFloat();

        System.out.println("Enter second number :");
        fValue2 = sobj.nextFloat();

        practice6 pobj = new practice6();

        fResult = pobj.AdditionOfTwoNumber(fValue1 , fValue2);

        System.out.println("Addition is :"+fResult);

    }
    
}
