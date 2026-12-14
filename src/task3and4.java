import java.util.Scanner;

public class task3and4 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Task 3
        int[] arr1 = new int[8];
        int count = 0;

        System.out.println("Task 3:");
        System.out.println("Enter 8 integers:");

        for (int i = 0; i < 8; i++) {
            arr1[i] = input.nextInt();

            if (arr1[i] >= 10 && arr1[i] <= 20) {
                count++;
            }
        }

        System.out.println("Count: " + count);

        System.out.println();

        // Task 4
        int[] arr2 = {8, 3, 5, 3, 9, 2, 6};

        int min = arr2[0];
        int index = 0;

        for (int i = 0; i < 7; i++) {
            if (arr2[i] < min) {
                min = arr2[i];
                index = i;
            }
        }

        System.out.println("Task 4:");
        System.out.println("Min: " + min + ", index: " + index);

        input.close();
    }
}
