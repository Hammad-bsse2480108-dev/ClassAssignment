public class Searching {

    public static int binarySearchIterative(int[] arr, int target) {

        int low = 0, high = arr.length - 1;
    
        while(low <= high) {
    
            int mid = (low + high) / 2;
    
            if(arr[mid] == target) return mid;
    
            else if(target > arr[mid])
                low = mid + 1;
            else
                high = mid - 1;
        }
    
        return -1;
    }

    public static int binarySearchRecursive(int[] arr, int low, int high, int target) {

        if(low > high) return -1;
    
        int mid = (low + high) / 2;
    
        if(arr[mid] == target) return mid;
    
        if(target < arr[mid])
            return binarySearchRecursive(arr, low, mid - 1, target);
    
        return binarySearchRecursive(arr, mid + 1, high, target);
    }

    public static int linearSearchRec(int[] arr, int target, int index) {

        if(index == arr.length) {
            return -1;   
        }

        if(arr[index] == target) {
            return index;
        }

        return linearSearchRec(arr, target, index + 1);
    }

    public static int findMin(int[] arr, int index) {
        if (index == arr.length - 1) {
            return arr[index];
        }
    
        int minOfRest = findMin(arr, index + 1);
        return Math.min(arr[index], minOfRest);
    }

    public static int findMax(int[] arr, int index) {
        if (index == arr.length - 1) {
            return arr[index];
        }
    
        int maxOfRest = findMax(arr, index + 1);
        return Math.max(arr[index], maxOfRest);
    }
    
    

    public static void main(String[] args) {
        int[] arr = {3, 8, 12, 20, 25, 30};

        int index = binarySearchIterative(arr, 20);
        System.out.println(index == -1 ? "Not Found" : "Found at index: " + index);

        int index2 = binarySearchRecursive(arr, 0, arr.length-1, 25);
        System.out.println(index2 == -1 ? "Not Found" : "Found at index: " + index2);

        int target = 12;
        int result = linearSearchRec(arr, target, 0);
        if(result == -1)
            System.out.println("Element not found");
        else
            System.out.println("Found at index: " + result);


        System.out.println("Minimum: " + findMin(arr, 0));
        System.out.println("Maximum: " + findMax(arr, 0));


        // Why binary search requires sorted data ?
        // Binary search needs sorted data because it decides to search left or right based on order,
        // which only works when elements are in sequence.


        // Complexities
        // Recursive Binary Search: Time → O(log n), Space → O(log n)
        // Recursive Linear Search: Time → O(n), Space → O(n)
    }
}
