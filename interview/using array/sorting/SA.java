class SA {
    public static void main(String args[]) {


        // CHECJ=KING ASCENDING OR DECENDING :
        int num[] = {4, 5, 6, 7, 9};  // you can test with any values
        boolean isSorted = true;       // assume array is sorted at first
        for (int i = 0; i < num.length - 1; i++) {
            if (num[i] > num[i + 1]) {   // if current > next, it's not sorted
                isSorted = false;
                break;                    // no need to check further
            }
        }
        if (isSorted)
            System.out.println("Array is sorted in ascending order.");
        else
            System.out.println("Array is NOT sorted.");


        // CONVERTING TO ASCENDING ORDER :
        int a[]={45,1,2,5,1,77,55,5};
        System.out.print("original array : ");
        for(int i=0;i<a.length;i++){
            System.out.print(a[i] + " ");
        }
        
        for(int i=0;i<a.length;i++){
            int temp;
            for(int j=i+1;j<a.length;j++){
                if(a[i]>a[j]){
             9       temp=a[i];
                    a[i]=a[j];
                    a[j]=temp;
                }
            }
        }
        System.out.print("\nAscending order: ");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
