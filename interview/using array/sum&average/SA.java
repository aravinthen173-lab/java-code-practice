import java.util.Scanner;

class SA {
    public static void main(String args[]) {

        // SUM AND AVERAGE OF ARRAY :
        Scanner sc = new Scanner(System.in);
        int marks[] = new int[5];

        System.out.print("Enter mark 1: ");
        marks[0] = sc.nextInt();
        System.out.print("Enter mark 2: ");
        marks[1] = sc.nextInt();
        System.out.print("Enter mark 3: ");
        marks[2] = sc.nextInt();
        System.out.print("Enter mark 4: ");
        marks[3] = sc.nextInt();
        System.out.print("Enter mark 5: ");
        marks[4] = sc.nextInt();

        // SUM OF MARKS :
        int sum = 0;
        for (int i = 0; i < marks.length; i++) {
            sum += marks[i];
        }

        System.out.println("\nSum of marks: " + sum);

        double avg = (double) sum / marks.length;  // ✅ typecast for accurate average
        System.out.println("Average: " + avg);

        sc.close();
    }
}
