import java.util.*;

class NumberX
{
    public void Display(int iNo)
    {
        int i = 0;

        for(i = 1; i <= iNo; i++)
        {
            if(i % 2 != 0)
            {
                System.out.println(i);
            }
        }
    }
}

class practice29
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