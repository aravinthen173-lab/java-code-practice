class OD{
    public static void main(String args[]){

        int a[]={2,5,6,4,7,22,55,66,5,4};
        int oddcount=0;
        int evencount=0;
        for(int i=0;i<a.length;i++){
            if(a[i]%2==0){
                evencount++;
            }
            else{
                oddcount++;
            }
        }
        System.out.println("odd count : "+ oddcount);
        System.out.println("even count : "+ evencount);

    }
}