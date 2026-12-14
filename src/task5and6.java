public class task5and6 {
    public static void main(String[] args) {

        // Task 5
        int[] arr1 = {1, 4, -2, 0, 8, 3};

        System.out.println("Task 5:");

        for (int i = 0; i < 6; i++) {
            arr1[i] = arr1[i] + 5;
            System.out.print(arr1[i] + " ");
        }

        System.out.println();
        System.out.println();

        // Task 6
        int[] arr2 = {6, 9, 3, 8, 6, 10, 2, 7};

        int count = 0;

        System.out.println("Task 6:");

        for (int i = 1; i < 8; i++) {
            if (arr2[i] > arr2[0]) {
                count++;
            }
        }

        System.out.println("Count: " + count);
    }
}

