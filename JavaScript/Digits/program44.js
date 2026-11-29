function CountDigit(no)
{
    let count = 0;
    let iDigit = 0;

    while(no != 0)
    {
        iDigit = no % 10;

        if(iDigit > 3 && iDigit < 7)
        {
            count++;
        }

        no = Math.floor(no / 10)   
    }

    return count;
}

function main()
{
    let iRet = CountDigit(834561);

    console.log("Digit is : ",iRet);
}

main();