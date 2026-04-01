public class Task2 {
    public static void main(String[] args) {
        int[] arr = new int[10];

        // Fill with random numbers 1–100
        for (int i = 0; i < arr.length; i++) {
            arr[i] = (int) (Math.random() * 100) + 1;
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        int min = arr[0];
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) min = arr[i];
            if (arr[i] > max) max = arr[i];
        }
        System.out.println("Min: " + min);
        System.out.println("Max: " + max);
    }
}