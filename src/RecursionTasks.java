public class RecursionTasks {

    // task1
    static void print1toN(int n) {
        if (n == 0) return;
        print1toN(n - 1);
        System.out.print(n + " ");
    }
    time: O(n)
    space:O(n)

    // task2
    static void printNto1(int n) {
        if (n == 0) return;
        System.out.print(n + " ");
        printNto1(n - 1);
    }
     time:O(n)
    space:O(n)

    // task3
    static int sumN(int n) {
        if (n == 1) return 1;
        return n + sumN(n - 1);
    }
     time:O(n)
    space:O(n)

    // task4
    static int factorial(int n) {
        if (n == 0 || n == 1) return 1;
        return n * factorial(n - 1);
    }
     time:O(n)
    space:O(n)

    // task5
    static int power(int a, int b) {
        if (b == 0) return 1;
        return a * power(a, b - 1);
    }
     time:O(a,b)
    space:O(b)

    // task6
    static int sumDigits(int n) {
        if (n == 0) return 0;
        return n % 10 + sumDigits(n / 10);
    }
     time:O(d)
    space:O(d)

    // task7
    static int countDigits(int n) {
        if (n == 0) return 0;
        return 1 + countDigits(n / 10);
    }
     time:O(d)
    space:O(d)

    // task8
    static void reverseNumber(int n) {
        if (n == 0) return;
        System.out.print(n % 10);
        reverseNumber(n / 10);
    }
         time:O(d)
    space:O(d)

    // task9
    static int fibonacci(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
     time:O(2^n)
    space:O(n)

    // task10
    static boolean isPalindrome(String s, int left, int right) {
        if (left >= right) return true;
        if (s.charAt(left) != s.charAt(right)) return false;
        return isPalindrome(s, left + 1, right - 1);
    }
     time:O(n)
    space:O(n)

    // task11
    static int sumArray(int[] arr, int n) {
        if (n == 0) return 0;
        return arr[n - 1] + sumArray(arr, n - 1);
    }
     time:O(n)
    space:O(n)

    // task12
    static int maxArray(int[] arr, int n) {
        if (n == 1) return arr[0];
        return Math.max(arr[n - 1], maxArray(arr, n - 1));
    }
     time:O(n)
    space:O(n)

    // task13
    static int countOccurrences(int[] arr, int n, int target) {
        if (n == 0) return 0;
        int count = (arr[n - 1] == target) ? 1 : 0;
        return count + countOccurrences(arr, n - 1, target);
    }
     time:O(n)
    space:O(n)

    // task14
    static boolean linearSearch(int[] arr, int n, int target) {
        if (n == 0) return false;
        if (arr[n - 1] == target) return true;
        return linearSearch(arr, n - 1, target);
    }
     time:O(n)
    space:O(n)

    // task15
    static boolean isSorted(int[] arr, int n) {
        if (n == 1) return true;
        if (arr[n - 1] < arr[n - 2]) return false;
        return isSorted(arr, n - 1);
    } time:O(n)
    space:O(n)


    //  main
    public static void main(String[] args) {

        // task1
        System.out.println("Task 1:");
        print1toN(5);

        // task2
        System.out.println("\nTask 2:");
        printNto1(5);

        // task3
        System.out.println("\nTask 3:");
        System.out.println(sumN(5));

        // task4
        System.out.println("Task 4:");
        System.out.println(factorial(5));

        // task5
        System.out.println("Task 5:");
        System.out.println(power(2, 4));

        // task6
        System.out.println("Task 6:");
        System.out.println(sumDigits(572));

        // task7
        System.out.println("Task 7:");
        System.out.println(countDigits(5729));

        // task8
        System.out.println("Task 8:");
        reverseNumber(1234);

        // task9
        System.out.println("\nTask 9:");
        System.out.println(fibonacci(6));

        // task10
        System.out.println("Task 10:");
        System.out.println(isPalindrome("level", 0, 4) ? "Palindrome" : "Not palindrome");

        // task11
        System.out.println("Task 11:");
        int[] arr1 = {3, 5, 2, 7};
        System.out.println(sumArray(arr1, arr1.length));

        // task12
        System.out.println("Task 12:");
        int[] arr2 = {4, 9, 1, 7, 3};
        System.out.println(maxArray(arr2, arr2.length));

        // task13
        System.out.println("Task 13:");
        int[] arr3 = {1, 2, 3, 2, 2, 5};
        System.out.println(countOccurrences(arr3, arr3.length, 2));

        // task14
        System.out.println("Task 14:");
        int[] arr4 = {4, 7, 1, 9, 3};
        System.out.println(linearSearch(arr4, arr4.length, 9) ? "Found" : "Not found");

        // task15
        System.out.println("Task 15:");
        int[] arr5 = {1, 2, 4, 7, 9};
        System.out.println(isSorted(arr5, arr5.length) ? "Sorted" : "Not sorted");
    }
}
