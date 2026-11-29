function CountOddDigit(no)
{
    let count = 0;
    let iDigit = 0;

    while(no != 0)
    {
        iDigit = no % 10;

        if(iDigit % 2 != 0)
        {
            count++;
        }

        no = Math.floor(no / 10)   
    }

    return count;
}

function main()
{
    let iRet = CountOddDigit(57381);

    console.log("Odd Digit is : ",iRet);
}

main();