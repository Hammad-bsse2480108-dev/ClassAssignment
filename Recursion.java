public class Recursion {

    public static int factorial(int n) {
        // Base case
        if (n == 1) {
            return 1;
        }
        // Recursive case
        return n * factorial(n - 1);
    }

    public static int fibonacci(int n) {
        // Base case
        if (n <= 1) {
            return n;
        }
        // Recursive case
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static int sumArray(int[] arr, int index) {
        // Base case
        if (index == arr.length) {
            return 0;
        }
        // Recursive case
        return arr[index] + sumArray(arr, index + 1);
    }

    public static boolean isSorted(int[] arr, int index) {
        // Base case
        if (index == arr.length - 1) {
            return true;
        }
        if (arr[index] > arr[index + 1]) {
            return false;
        }
        return isSorted(arr, index + 1);
    }

    public static int findMin(int[] arr, int index) {
        // Base case
        if (index == arr.length - 1) {
            return arr[index];
        }
        // Recursive case
        int minRest = findMin(arr, index + 1);
        return Math.min(arr[index], minRest);
    }

    public static int findMax(int[] arr, int index) {
        // Base case
        if (index == arr.length - 1) {
            return arr[index];
        }
        // Recursive case
        int maxRest = findMax(arr, index + 1);
        return Math.max(arr[index], maxRest);
    }

    public static void main(String[] args) {

        // Factorial of 5
        System.out.println("Factorial of 5: " + factorial(5));

        // Fibonacci number at position 6
        System.out.println("Fibonacci at position 6: " + fibonacci(6));

        // Sum of array elements
        int[] arr1 = {2, 4, 6, 8};
        System.out.println("Sum of array: " + sumArray(arr1, 0));

        // Check if array is sorted
        int[] arr2 = {3, 5, 7, 9};
        System.out.println("Array is sorted: " + isSorted(arr2, 0));

        // Find minimum and maximum
        int[] arr3 = {3, 8, 12, 20, 25, 30};
        System.out.println("Minimum element: " + findMin(arr3, 0));
        System.out.println("Maximum element: " + findMax(arr3, 0));
    }
}
