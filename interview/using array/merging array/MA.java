import java.util.Arrays;

class MA {
    public static void main(String args[]) {

        // MERGING TWO SORTED ARRAYS :
        int a1[] = {1,2, 5,11, 8};
        int a2[] = {2, 3, 4, 7, 9, 10};

        int s1 = a1.length;
        int s2 = a2.length;
        int newA[] = new int[s1 + s2];      // New array to store merged result
        int i = 0, j = 0, k = 0;            // Index variables for a1, a2, and newA
        
        while (i < s1 && j < s2) {          // Compare elements from both arrays and insert the smaller one
            if (a1[i] < a2[j]) {
                newA[k] = a1[i];
                k++;
                i++;
            } else {
                newA[k] = a2[j];
                k++;
                j++;
            }
        }  
        while (i < s1) {                    // Copy remaining elements (if any) from a1
            newA[k++] = a1[i++];
        }
        while (j < s2) {                    // Copy remaining elements (if any) from a2
            newA[k++] = a2[j++];
        } 
        System.out.println("Merged Array: " + Arrays.toString(newA));   // Print merged array
    }
}
