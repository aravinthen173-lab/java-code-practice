class RA{
    public static void main(String args[]){

        // REVERSE AN ARRAY :
        int a[] = {1, 2, 3, 4, 5, 6};
        int i = 0;
        int j = a.length - 1;
        int temp;

        System.out.println("without reverse :");
        for(int num : a){                           // FOR EACH LOOP
            System.out.print(num + " ");
        }
        System.out.println();

        while (i < j) {
            temp = a[i];
            a[i] = a[j];
            a[j] = temp;

            i++;
            j--;
        }

        // Print reversed array
        System.out.println("Reversed array:");
        for (int num : a) {
            System.out.print(num + " ");
        }

        
        

    }
}