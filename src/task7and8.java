public class task7and8 {
    public static void main(String[] args) {

        // Task 7
        int[] arr1 = {3, 8, 5, 2, 7, 4, 9, 6};
        int[] arr2 = new int[8];

        int count = 0;

        System.out.println("Task 7:");

        for (int i = 0; i < 8; i++) {
            if (arr1[i] % 2 == 0) {
                arr2[count] = arr1[i];
                count++;
            }
        }

        for (int i = 0; i < count; i++) {
            System.out.print(arr2[i] + " ");
        }

        System.out.println();
        System.out.println();

        // Task 8
        int[] temperatures = {18, 20, 22, 19, 21, 24, 16};

        int sum = 0;
        int above = 0;

        System.out.println("Task 8:");

        for (int i = 0; i < 7; i++) {
            sum += temperatures[i];
        }

        double average = sum / 7.0;

        for (int i = 0; i < 7; i++) {
            if (temperatures[i] > average) {
                above++;
            }
        }

        System.out.println("Average: " + average);
        System.out.println("Above: " + above);
    }
}
