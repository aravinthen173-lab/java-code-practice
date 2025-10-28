class pattern_type{
    public static void main(String args[]){
        
        for (int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                System.out.print("*");
            }
            System.out.println("");
        }


        // * * * * *
        // * * * * *
        // * * * * *
        // * * * * *
        // * * * * *

       

        for (int i=1;i<=5;i++){
            for(int j=5;j>=1;j--){
                System.out.print(j);
            }
            System.out.println("");
        }

        // 54321
        // 54321
        // 54321
        // 54321
        // 54321

        for (int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                System.out.print(i);
            }
            System.out.println("");
        }

        // 11111
        // 22222
        // 33333
        // 44444
        // 55555

        int k=0;
        for (int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                k+=1;
                System.out.print(k + " ");
            }
            System.out.println("");
        }

        // 1 2 3 4 5
        // 6 7 8 9 10
        // 11 12 13 14 15
        // 16 17 18 19 20
        // 21 22 23 24 25


        for(char i='A';i<='E';i++){
            for(char j='A';j<='E';j++){
                System.out.print(i);
            }
            System.out.println("");
        }

        // AAAAA
        // BBBBB
        // CCCCC
        // DDDDD
        // EEEEE

        for(char i='E';i>='A';i--){
            for(char j='A';j<='E';j++){
                System.out.print(i);
            }
            System.out.println("");
        }

        // EEEEE
        // DDDDD
        // CCCCC
        // BBBBB
        // AAAAA


        for(char i='E';i>='A';i--){
            for(char j='E';j>='A';j--){
                System.out.print(j);
            }
            System.out.println("");
        }

        // EDCBA
        // EDCBA
        // EDCBA
        // EDCBA
        // EDCBA

        char c='A';
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                System.out.print(c);
                c+=1;
            }
            System.out.println("");
        }

        // ABCDE
        // FGHIJ
        // KLMNO
        // PQRST
        // UVWXY

       
        for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println("");
            }

        // *
        // **
        // ***
        // ****
        // *****

        for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            System.out.println("");
            }

        // 1
        // 12
        // 123
        // 1234
        // 12345


        char f='A';
        for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                System.out.print(f);
                f++;
            }
            System.out.println("");
            }

        // A
        // BC
        // DEF
        // GHIJ
        // KLMNO


        for (char i = 'A'; i <= 'E'; i++) {
            for (int j = 1; j <= (i - 'A' + 1); j++) {
                 System.out.print(i);
                }
            System.out.println();
            }

        // A
        // BB
        // CCC
        // DDDD
        // EEEEE


        for (int i = 1; i <= 5; i++) {
            for (char J = 'A'; J < 'A' + i; J++) {
                System.out.print(J);
            }
            System.out.println();
        }
        // A
        // AB
        // ABC
        // ABCD
        // ABCDE
        
        for (int i = 1; i <= 5; i++) {
            for (char J = 'E'; J > 'E' - i; J--) {
                System.out.print(J);
            }
            System.out.println("");
        }
        
        // E
        // ED
        // EDC
        // EDCB
        // EDCBA


        for (int i = 5; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }


        // *****
        // ****
        // ***
        // **
        // *

        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("0");
            }
            for (int j=5;j>=i;j--){
                System.out.print("*");
            }
            System.out.println("");
        }

        // 0*****
        // 00****
        // 000***
        // 0000**
        // 00000*

        for(int i=1;i<=5;i++){
            for(int j=5;j>=i;j--){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            for(int j=2;j<=i;j++){
                System.out.print("*");
            }
            System.out.println("");
        }

        //      *
        //     ***
        //    *****
        //   *******
        //  *********

        // upper star :
        for(int i=5;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println("");
        }
        // lower star :
        for(int i=2;i<=5;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println("");
        }

        // *****
        // ****
        // ***
        // **
        // *
        // **
        // ***
        // ****
        // *****

        for (int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                if((i+j)%2==0){
                    System.out.print("0 ");
                }
                else{
                    System.out.print("1 ");
                }
            }
            System.out.println("");
        }

        // 0
        // 1 0
        // 0 1 0
        // 1 0 1 0
        // 0 1 0 1 0

        for(int i=0;i<=5;i++){
            for(int j=0;j<=5;j++){
                if(i==0 || j==0 || i==5 || j==5){
                    System.out.print("*");
                } 
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        // ******
        // *    *
        // *    *
        // *    *
        // *    *
        // ******

        for(int i=1;i<=5;i++){
            for(int j=1;j<=5-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print(i+ " ");
            }
            System.out.println();
        }

            //     1
            //    2 2
            //   3 3 3
            //  4 4 4 4
            // 5 5 5 5 5


        for(int i=1;i<=5;i++){
            for(int j=1;j<=i-1;j++){
                System.out.print(" ");
            }
            for(int j=i;j<=5;j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }

        

        // 1 2 3 4 5
        //  2 3 4 5
        //   3 4 5
        //    4 5
        //     5


        for(int i=5;i>=1;i--){
            for( int j=1;j<=i-1;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=5;j++){
                System.out.print("*");
            }
            System.out.println();
        }

        //     *****
        //    *****
        //   *****
        //  *****
        // *****
        
        for (int i = 0; i <= 5; i++) {
            for (int j = 5; j >= i + 1; j--) {
                System.out.print("  ");
            }
            for (int j = i; j >= 1; j--) {
            System.out.print(j + " ");
            }
            for (int j = 2; j <= i; j++) {
            System.out.print(j+ " ");
            }
        
            System.out.println();
        }

        //         1
        //       2 1 2
        //     3 2 1 2 3
        //   4 3 2 1 2 3 4
        // 5 4 3 2 1 2 3 4 5

        for(int i=5;i>=1;i--){
            for(int j=1;j<=i-1;j++){
                System.out.print(" ");
            }
            for(int j=5;j>=i;j--){
                System.out.print("*");
            }
            for(int j=4;j>=i;j--){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=1;i<=5;i++){
            for( int j=1;j<=i-1;j++){
                System.out.print(" ");
            }
            for(int j=5;j>=i;j--){
                System.out.print("*");
            }
            for(int j=4;j>=i;j--){
                System.out.print("*");
            }
            System.out.println();
        }

        //     *
        //    ***
        //   *****
        //  *******
        // *********
        // *********
        //  *******
        //   *****
        //    ***
        //     *

        for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            for(int j=5;j>=i+1;j--){
                System.out.print("  ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
         for(int i=1;i<=5;i++){
            for(int j=5;j>=i;j--){
                System.out.print("*");
            }
            for(int j=1;j<=i-1;j++){
                System.out.print("  ");
            }
            for(int j=5;j>=i;j--){
                System.out.print("*");
            }
            System.out.println();
        }

        // *        *
        // **      **
        // ***    ***
        // ****  ****
        // **********
        // **********
        // ****  ****
        // ***    ***
        // **      **
        // *        *


        for(int i=1;i<=5;i++){
            for(int j = 1;j<=i-1;j++){
                System.out.print(" ");
            }
            for(int j = i;j<=5;j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }
          for(int i=1;i<5;i++){
            for(int j = 1;j<=5-i-1;j++){
                System.out.print(" ");
            }
            for(int j =5- i;j<=5;j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }

        // 1 2 3 4 5
        //  2 3 4 5
        //   3 4 5
        //    4 5
        //     5
        //    4 5
        //   3 4 5
        //  2 3 4 5
        // 1 2 3 4 5

         for(int i=1;i<=5;i++){
            for(int j=1;j<=5-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=2*i-1;j++){
                if(i==5  || j==1 || j==2*i-1){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
            }

        //     *
        //    * *
        //   *   *
        //  *     *
        // *********
            
        for(int i=1;i<=5;i++){
            for(int j=1;j<=i-1;j++){
                System.out.print(" ");
            }
            for(int j=5;j>=i;j--){
                if(j==5|| i==1){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
                
            }
            for(int j=5;j>=i+1;j--){
                if(j==i+1 || i==1){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        // *********
        //  *     *
        //   *   *
        //    * *
        //     *
        
        for(int i=1;i<=5;i++){
            for(int j=5;j>=i+1;j--){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                 if(j==1){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            for(int j=1;j<=i-1;j++){
                 if(j==i-1){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }

            System.out.println();
        }

        for(int i=1;i<=5;i++){
            for(int j=1;j<=i-1;j++){
                System.out.print(" ");
            }
            for(int j=5;j>=i;j--){
               if(j==5 ){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            for(int j=5;j>=i+1;j--){
                if(j==i+1){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        //     *        
        //    * *
        //   *   *
        //  *     *
        // *       *
        // *       *
        //  *     *
        //   *   *
        //    * *
        //     *


        for(int i=1;i<=7;i++){
            for(int j=1;j<=7;j++){
                if(j==1 || j==7 || i==j || i+j==7+1){
                     System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
               
            }
            System.out.println();
        }

        // *     *
        // **   **
        // * * * *
        // *  *  *
        // * * * *
        // **   **
        // *     *





        }
    }
