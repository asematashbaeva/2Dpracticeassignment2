public class task1and2 {
    public static void main(String[] args) {

        // Task 1
        int[] arr1 = {4, 7, 9, 2, 5, 8, 1, 6};

        System.out.println("Task 1:");

        for (int i = 0; i < 8; i += 2) {
            System.out.print(arr1[i] + " ");
        }

        System.out.println();
        System.out.println();

        // Task 2
        int[] arr2 = {3, -2, 0, 7, -4, 5, 2, -1, 6, -3};

        int sum = 0;

        System.out.println("Task 2:");

        for (int i = 0; i < 10; i++) {
            if (arr2[i] > 0) {
                sum += arr2[i];
            }
        }

        System.out.println("Sum: " + sum);
    }
}
