class GS{
    public static void main(String args[]){

        
        int values[]={23,45,66,2,98};

        //  FINDING SMALLEST NUMBER :

        int Sval=values[0];
        for(int i=0;i<values.length;i++){
            if(Sval>values[i]){
                Sval=values[i];
            }
        }
        System.out.println("Smallest value in array :"+ Sval);

        // FINDING LARGEST NUMBER :

        int Lval=values[0];
        for(int i=0;i<values.length;i++){
            if(Lval<values[i]){
                Lval=values[i];
            }
        }
        System.out.println("largest value in array : " + Lval);

        // FINDING SECOND LARGEST NUMBER :

        int a[]={23,45,66,2,98};
        int max1=a[0];
        int max2=a[1];
        if(a[0]>a[1]){
            max1=a[0];
            max2=a[1];
        }
        else{
            max1=a[1];
            max2=a[0];
        }
        for(int i=2;i<a.length;i++){
            if(a[i]>max1){
                max2=max1;
                max1=a[i];
            }
            else if(a[i]>max2){
                max2=a[i];
            }
        }
        System.out.println("1st max number : " + max1);
        System.out.println("2nd max number : " + max2);


        // FINDING SECOND LARGEST NUMBER :

        // int a[]={23,45,66,2,98};
        int min1=a[0];
        int min2=a[1];
        if(a[0]>a[1]){
            min1=a[0];
            min2=a[1];
        }
        else{
            min1=a[1];
            min2=a[0];
        }
        for(int i=2;i<a.length;i++){
            if(a[i]<min1){
                min2=min1;
                min1=a[i]; 
            }
            else if(a[i]<min2){
                min2=a[i];
            }
        }
        System.out.println("1st smallest number : " + min1);
        System.out.println("2nd smallest number : " + min2);


    }
}