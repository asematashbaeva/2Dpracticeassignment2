public class task9and10 {
    public static void main(String[] args) {

        // Task 9
        int[][] arr1 = {
                {1, 2, 3},
                {4, 5, 6}
        };

        System.out.println("Task 9:");

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(arr1[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println();

        // Task 10
        int[][] arr2 = {
                {0, 2, 3},
                {4, 0, 6},
                {0, 8, 0}
        };

        int count = 0;

        System.out.println("Task 10:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (arr2[i][j] == 0) {
                    count++;
                }
            }
        }

        System.out.println("Zeros: " + count);
    }
}
