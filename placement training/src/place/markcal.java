package place;
import java.util.Scanner;

class markcal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of subjects:");
        int n = sc.nextInt();

        int marks[] = new int[n];
       int total = 0;

        for (int i = 0; i < n; i++) {
            System.out.println("Enter mark:");
            marks[i] = sc.nextInt();

            total = total + marks[i];
        }

        float average = (float) total / n;
        float percentage = (float) total / (n * 100) * 100;

        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
        System.out.println("Percentage: " + percentage + "%");
    }
}












  