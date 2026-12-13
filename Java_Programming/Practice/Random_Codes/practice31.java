import java.util.*;

class NumberX
{
    public void Number(int iNo)
    {
        if(iNo <= 50)
        {
            System.out.println("This number is small");
        }
        else if(iNo > 50 && iNo <= 100)
        {
            System.out.println("This number is medium");
        }
        else 
        {
            System.out.println("This number is large");
        }
    }
}

class practice31
{
    public static void main(String A []) 
    {
        Scanner sobj = new Scanner(System.in);

        int iValue = 0;

        System.out.println("Enter the number :");
        iValue = sobj.nextInt();

        NumberX nobj = new  NumberX();

        nobj.Number(iValue);
    }
}