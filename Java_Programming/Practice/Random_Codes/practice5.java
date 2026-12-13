import java.util.*;

class ArithmaticX
{   
        public float  Addition(float iNo, float  iNo2)
        {
            float iRet = 0;

            iRet = iNo + iNo2;

            return iRet;
        }
}

class practice5
{
    public static void main(String[] args) 
    {
        Scanner sobj = new Scanner(System.in);
        float iValue1 = 0;
        float iValue2 = 0; 

        System.out.println("Enter First number :");
        iValue1 = sobj.nextFloat();

        System.out.println("Enter second number :");
        iValue2 = sobj.nextFloat();

        ArithmaticX aobj = new ArithmaticX();

        float iResult = 0;

        iResult = aobj.Addition(iValue1, iValue2);

        System.out.println("Addition is :"+iResult);

    }
}