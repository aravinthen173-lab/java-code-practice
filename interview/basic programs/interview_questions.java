class Interview_questions{

    public static void main(String args[]){
        
        // SWAPPING TWO NUMBERS :(with 3 variable)

        int a = 5;
        int b = 10;
        System.out.println("before swapping :");
        System.out.println("A : "+ a);
        System.out.println("B : " + b);
        int c = a;
        a = b;
        b = c;
        System.out.println("after swapping :");
        System.out.println("A : "+ a);
        System.out.println("B : " + b);
        System.out.println("--------------------------------------------------------------------------");
        // SWAPPING TWO NUMBERS :(without 3 variable)

        int snum1 = 10;
        int snum2 = 20;

        System.out.println("Before swapping: a = " + snum1 + ", b = " + snum2);

        snum1 = snum1 + snum2; // a now holds the sum of original a and b
        snum2 = snum1 - snum2; // b now holds the original value of a (a+b - b = a)
        snum1 = snum1 - snum2; // a now holds the original value of b (a+b - original a = b)

        System.out.println("After swapping: a = " + snum1 + ", b = " + snum2);
        System.out.println("--------------------------------------------------------------------------");
        
        // GREATEST OF 3 NUMBERS :

        int num1 , num2 , num3;
        num1=132;
        num2=3345;
        num3=1144;
        if (num1>num2){
            if(num1>num3){
                System.out.println(num1 + " is greater");
            }
            else{
                System.out.println(num3 + " is greater");
            }
        }
        else{
            System.out.println(num2 + " is greater");
        }
        System.out.println("--------------------------------------------------------------------------");

        // FACTORIAL OF NUMBERS : (5!= 1*2*3*4*5)
        
        int fnum=5;
        int fact=1;
        for(int i=1;i<=fnum;i++){
            fact*=i;
        }
        System.out.println("Factioral of " + fnum + " is " + fact);
        System.out.println("--------------------------------------------------------------------------");




        // PRIME NUMBERS :(only divisible by 2 numbers)

        int pnum=16;
        int pcount=0;
        for(int i=1;i<=pnum;i++){
            if(pnum%i==0){
                pcount++;
            }
        }
        if(pcount==2){
            System.out.println(pnum + " is a prime number");
        }
        else{
           System.out.println(pnum + " is not a prime number"); 
        }
        System.out.println("--------------------------------------------------------------------------");

        // FEBONISIS SERIES : ( 7! = 1, 1, (1+1), (2+1), (2+3), (5+3), (8+5))

        int n=12;
        int f1=1;
        int f2=1;
        System.out.print("Febonisis series of " + n + " : " + f1 + " " + f2 + " ");
        for (int i=3;i<=n;i++){
            int f3=f1+f2;
            System.out.print(f3 + " " );
            f1= f2;
            f2=f3;
        }
        System.out.println();

        System.out.println("--------------------------------------------------------------------------");

        // ARMSTROM NUMBER : (sum of cube of all number is 
        // equals to the original number is called as a armstrom number)
        int anum=153;
        int original = anum;
        int asum=0;
        while (anum>0){
            int k=anum%10;
            asum+=Math.pow(k,3);
            anum=anum/10;
        }
        if(asum==original){
            System.out.println(asum + " is a armstrom number.");
        }
        else{
            System.out.println(asum + " is not a armstrom number.");
        }
        System.out.println("--------------------------------------------------------------------------");

        // PALIMDROM (STRING): (MALAYALAM --  IN REVERSE ALSO MALAYALAM)
        String pval="amma";
        String preverse = "";
        for(int i = pval.length()-1;i>=0;i--){
            preverse=preverse + pval.charAt(i);
        }
        if(pval.equals(preverse)){
            System.out.println(pval + " is a palindrome..");
        }
        else{
           System.out.println(pval + " is not a palindrome.."); 
        }
        System.out.println("--------------------------------------------------------------------------");


        // REVERSE (NUMBER):

        int number = 987654321;
        System.out.print("Given number : "+ number);
        int rnumber = 0;
        while (number>0){
            int pcheck= number%10;
            rnumber= (rnumber*10)+pcheck;
            number=number/10;
        } 
        System.out.println("\nReversed number : "+rnumber);
        System.out.println("--------------------------------------------------------------------------");


        // PERFECT NUMBER :

        int pernum = 28;
        int persum=0;
        for (int i=1;i<pernum;i++){
            if(pernum%i==0){
                persum+=i;
            }
        }
        if(persum==pernum){
            System.out.println(pernum + " is a perfect number.");
        }
        else{
            System.out.println(pernum + " is not a perfect number.");
        }
        System.out.println("--------------------------------------------------------------------------");

        // FINDING PERFECT NUMBER OF THE GIVEN NTH NUMBER :

        int perfectn = 10000;  
        System.out.println("Perfect numbers from 1 to " + perfectn + " are:");
        for (int perfectnum = 1; perfectnum <= perfectn; perfectnum++) {
            int perfectsum = 0;
            // Find divisors of num (excluding num itself)
            for (int i = 1; i < perfectnum; i++) {
                if (perfectnum % i == 0) {
                    perfectsum += i;
                }
            }
            if (perfectsum == perfectnum) {
                System.out.println(perfectnum);
            }
        }
        System.out.println("--------------------------------------------------------------------------");

    }

       } ;
    