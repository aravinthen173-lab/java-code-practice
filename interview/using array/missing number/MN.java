class MN{
    public static void main(String args[]){

        // FINDING THE MISSING NUMBER :
        int a[]={1,2,3,5};
        int n=a.length+1;
        int sum=0;
        int expexted_sum=(n*(n+1)/2);
        for(int i=0;i<a.length;i++){
            sum+=a[i];
        }
        System.out.println("Actual sum :" + sum);
        System.out.println("expected sum :" + expexted_sum);
        int miss_num=expexted_sum-sum;
        System.out.println("missing number :" + miss_num);


    }
}