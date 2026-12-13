import java.util.*;

class NumberX
{
    void Display(int iNo)
    {
        int iCnt = 0;

       while(iCnt < iNo)
       {
            System.out.println("#");
            iCnt++;
       }
    }
}

class practice12
{
    public static void main(String A [])
    {
        Scanner sobj = new Scanner(System.in);

        int iValue = 0;

        System.out.println("Enter the number :");
        iValue = sobj.nextInt();

        NumberX nobj = new NumberX();

        nobj.Display(iValue);
    }
}