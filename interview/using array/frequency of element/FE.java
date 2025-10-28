class FE{
    public static void main(String args[]){

        //  COUNTING NUMBER OF SAME ELEMENT IN A ARRAY :

        int a[]={1,3,4,4,4,5,2};
        int count1=0;
        int c=4;
        for(int i=0;i<a.length;i++){
            if(a[i] == c){
                count1++;
            }
        }
        if(count1>0){
            System.out.println("the count of " + c + " :" + count1);
        }
        else{
            System.out.println("no count on that number");
        }
        
        // int a[]={12,22,22,56,4,5,6,5,1};
        // boolean check=false;
        // int count=0;
        // for(int i=0;i<a.length-1;i++){
        //     for(int j=i+1;j<a.length;j++){
        //         if(a[i]==a[j]){
        //             System.out.println(a[i] + " is the duplicated value");
        //             check=true;
                    
        //         }
        //     }
        // }
        // if(check==false){
        //      System.out.println("no duplication.");
        // }


        // PRINTING AND COUNTING THE DUPLIACTED VALUES :

        int arr[] = {12, 15, 12, 15, 55, 69, 12};
        int freq[] = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            int count = 1;
            // Skip already counted elements
            if (freq[i] == -1)
                continue;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                    freq[j] = -1; // Mark duplicate
                } 
            }
            freq[i] = count;
        }
        int countOfDuplicates = 0;

        // Print duplicates and their frequency
        for (int i = 0; i < arr.length; i++) {
            if (freq[i] > 1) {
                countOfDuplicates++;
                System.out.println(arr[i] + " appears " + freq[i] + " times.");
            }
        }
        System.out.println("Total number of duplicate elements: " + countOfDuplicates);

    }
}