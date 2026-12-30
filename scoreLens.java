
import java.util.*;

public class scoreLens {

    // MODULE 1: ALGORITHMIC THINKING

    // 1. Score Calculation - O(1)
    static void scoreCalculation(int runs, int extras) {
        System.out.println("Total Score: " + (runs + extras));
    }

    // 2. Binary Search - O(log n)
    static void binarySearch(int[] scores, int target) {
        int low = 0, high = scores.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (scores[mid] == target) {
                System.out.println("Score Found");
                return;
            } else if (scores[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        System.out.println("Score Not Found");
    }

    // 3. Display Ball Scores - O(n)
    static void displayBallScores(int[] runs) {
        for (int i = 0; i < runs.length; i++) {
            System.out.println("Ball " + (i + 1) + ": " + runs[i]);
        }
    }

    // 4. Sort Player Scores - O(n log n)
    static void sortScores(int[] scores) {
        Arrays.sort(scores);
        System.out.println(Arrays.toString(scores));
    }

    // 5. Compare Every Score - O(n^2)
    static void compareScores(int[] scores) {
        for (int i = 0; i < scores.length; i++) {
            for (int j = 0; j < scores.length; j++) {
                System.out.println(scores[i] + " vs " + scores[j]);
            }
        }
    }

    // 6. Generate Subsets - O(2^n)
    static void generateSubsets(String[] players, int i, String result) {
        if (i == players.length) {
            System.out.println(result);
            return;
        }

        generateSubsets(players, i + 1, result);
        generateSubsets(players, i + 1, result + players[i] + " ");
    }

    // 7. Total Runs - O(n)
    static void totalRuns(int[] runs) {
        int total = 0;

        for (int run : runs) {
            total += run;
        }

        System.out.println("Total Runs: " + total);
    }

    // 8. Linear Search - O(n)
    static void linearSearch(int[] scores, int target) {
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] == target) {
                System.out.println("Found at index: " + i);
                return;
            }
        }
        System.out.println("Score Not Found");
    }

    // 9. Brute Force Range Sum - O(n)
    static void bruteForceSum(int[] runs, int left, int right) {
        int total = 0;

        for (int i = left; i <= right; i++) {
            total += runs[i];
        }

        System.out.println("Range Runs: " + total);
    }

    // 10. Prefix Sum - O(n) preprocessing
    static void prefixSum(int[] runs, int left, int right) {
        int[] prefix = new int[runs.length + 1];

        for (int i = 0; i < runs.length; i++) {
            prefix[i + 1] = prefix[i] + runs[i];
        }

        System.out.println("Range Runs: "
                + (prefix[right + 1] - prefix[left]));
    }

    // 11. Recursive Sum - O(n)
    static int recursiveSum(int[] runs, int n) {
        if (n == 0) {
            return 0;
        }

        return runs[n - 1] + recursiveSum(runs, n - 1);
    }

    // 12. Feasibility Check - O(1)
    static void feasibilityCheck(int deliveries) {
        if (deliveries <= 10000) {
            System.out.println("Input is Feasible");
        } else {
            System.out.println("Input is Too Large");
        }
    }

    // MODULE 2: RECURSION

    // 13. Factorial - O(n)
    static int factorial(int n) {
        if (n <= 1) {
            return 1;
        }

        return n * factorial(n - 1);
    }

    // 14. Fibonacci - O(2^n)
    static int fibonacci(int n) {
        if (n <= 1) {
            return n;
        }

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // 15. Power Calculation - O(n)
    static int power(int base, int p) {
        if (p == 0) {
            return 1;
        }

        return base * power(base, p - 1);
    }

    // 16. Print Numbers Using Recursion - O(n)
    static void printNumbers(int n) {
        if (n <= 0) {
            return;
        }

        printNumbers(n - 1);
        System.out.print(n + " ");
    }

    // 17. Reverse Array Using Recursion - O(n)
    static void reverseArray(int[] arr, int left, int right) {
        if (left >= right) {
            return;
        }

        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;

        reverseArray(arr, left + 1, right - 1);
    }

    // 18. Palindrome Using Recursion - O(n)
    static boolean palindrome(String s, int left, int right) {
        if (left >= right) {
            return true;
        }

        if (s.charAt(left) != s.charAt(right)) {
            return false;
        }

        return palindrome(s, left + 1, right - 1);
    }

    // 19. Generate Permutations - O(n * n!)
    static void permutations(String s, String result) {
        if (s.length() == 0) {
            System.out.println(result);
            return;
        }

        for (int i = 0; i < s.length(); i++) {
            permutations(
                s.substring(0, i) + s.substring(i + 1),
                result + s.charAt(i)
            );
        }
    }

    // 20. Recursive Number Sum - O(n)
    static int numberSum(int n) {
        if (n <= 0) {
            return 0;
        }

        return n + numberSum(n - 1);
    }

    // 21. Iteration vs Recursion
    static int iterativeSum(int n) {
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        return sum;
    }

    // MODULE 3: ARRAYLIST AND STRING METHODS

    // 22. ArrayList Operations
    static void arrayListOperations() {
        ArrayList<String> players = new ArrayList<>();

        players.add("Virat");
        players.add("Rohit");
        players.add("Dhoni");

        System.out.println("Player List: " + players);
        System.out.println("First Player: " + players.get(0));

        players.remove("Dhoni");

        System.out.println("After Removing: " + players);
        System.out.println("Contains Virat: "
                + players.contains("Virat"));
        System.out.println("Total Players: " + players.size());
    }

    // 23. String Methods
    static void stringMethods(String name) {
        System.out.println("Player Name: " + name);
        System.out.println("Length: " + name.length());
        System.out.println("Uppercase: " + name.toUpperCase());
        System.out.println("Lowercase: " + name.toLowerCase());
        System.out.println("First Character: " + name.charAt(0));

        int end = Math.min(3, name.length());

        System.out.println("Substring: " + name.substring(0, end));
        System.out.println("Contains Vir: " + name.contains("Vir"));
        System.out.println("Replace: "
                + name.replace("Virat", "Player"));
        System.out.println("Equals Virat: " + name.equals("Virat"));
    }

    // 24. Prefix Sum Array
    static void prefixSumArray(int[] runs, Scanner sc) {
        int[] prefix = new int[runs.length + 1];

        for (int i = 0; i < runs.length; i++) {
            prefix[i + 1] = prefix[i] + runs[i];
        }

        System.out.println("Prefix Sum: "
                + Arrays.toString(
                    Arrays.copyOfRange(prefix, 1, prefix.length)
                ));

        System.out.print("Enter Left Index: ");
        int left = sc.nextInt();

        System.out.print("Enter Right Index: ");
        int right = sc.nextInt();

        if (left >= 0 && right < runs.length && left <= right) {
            int total = prefix[right + 1] - prefix[left];
            System.out.println("Range Sum: " + total);
        } else {
            System.out.println("Invalid Range");
        }
    }

    // MODULE 4: SEARCHING AND BINARY SEARCH

    // 25. Linear Search - O(n)
    static void linearSearchModule4(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                System.out.println("Found at index: " + i);
                return;
            }
        }

        System.out.println("Element Not Found");
    }

    // 26. Binary Search - O(log n)
    static int binarySearchModule4(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return -1;
    }

    // 27. First Occurrence - O(log n)
    static int firstOccurrence(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        int answer = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                answer = mid;
                high = mid - 1;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return answer;
    }

    // 28. Last Occurrence - O(log n)
    static int lastOccurrence(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        int answer = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                answer = mid;
                low = mid + 1;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return answer;
    }

    // 29. Lower Bound - O(log n)
    static int lowerBound(int[] arr, int target) {
        int low = 0;
        int high = arr.length;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }

    // 30. Upper Bound - O(log n)
    static int upperBound(int[] arr, int target) {
        int low = 0;
        int high = arr.length;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] <= target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }

    // 31. Search in Rotated Sorted Array - O(log n)
    static int rotatedSearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                return mid;
            }

            if (arr[low] <= arr[mid]) {
                if (target >= arr[low] && target < arr[mid]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            } else {
                if (target > arr[mid] && target <= arr[high]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }

        return -1;
    }

    // 32. Binary Search on Answer
    static boolean canDeliver(int[] packages, int days, int capacity) {
        int usedDays = 1;
        int currentLoad = 0;

        for (int weight : packages) {
            if (weight > capacity) {
                return false;
            }

            if (currentLoad + weight > capacity) {
                usedDays++;
                currentLoad = weight;
            } else {
                currentLoad += weight;
            }
        }

        return usedDays <= days;
    }

    static int minimumCapacity(int[] packages, int days) {
        if (packages.length == 0 || days <= 0) {
            return -1;
        }

        int low = 0;
        int high = 0;

        for (int weight : packages) {
            low = Math.max(low, weight);
            high += weight;
        }

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (canDeliver(packages, days, mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }

    // 33. Monotonic Feasibility Check
    static void monotonicCheck(int[] packages, int days) {
        int capacity = minimumCapacity(packages, days);

        if (capacity == -1) {
            System.out.println("Invalid Input");
            return;
        }

        System.out.println("Minimum Capacity: " + capacity);

        System.out.println("Capacity " + capacity + ": "
                + canDeliver(packages, days, capacity));

        System.out.println("Capacity " + (capacity + 1) + ": "
                + canDeliver(packages, days, capacity + 1));
    }

    // 34. Search in 2D Sorted Array - O(rows + columns)
    static boolean search2D(int[][] matrix, int target) {
        if (matrix.length == 0 || matrix[0].length == 0) {
            return false;
        }

        int row = 0;
        int col = matrix[0].length - 1;

        while (row < matrix.length && col >= 0) {
            if (matrix[row][col] == target) {
                return true;
            } else if (matrix[row][col] > target) {
                col--;
            } else {
                row++;
            }
        }

        return false;
    }

    // 35. Compare Searching Strategies
    static void compareSearch(int[] arr, int target) {
        long start = System.nanoTime();

        int linearResult = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                linearResult = i;
                break;
            }
        }

        long linearTime = System.nanoTime() - start;

        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        start = System.nanoTime();

        int binaryResult = binarySearchModule4(sorted, target);

        long binaryTime = System.nanoTime() - start;

        System.out.println("Linear Search Index: " + linearResult);
        System.out.println("Binary Search Index in Sorted Array: "
                + binaryResult);

        System.out.println("Linear Time (ns): " + linearTime);
        System.out.println("Binary Time (ns): " + binaryTime);
    }

    // 36. Searching Complexity
    static void searchingComplexity() {
        System.out.println("Linear Search: O(n)");
        System.out.println("Binary Search: O(log n)");
        System.out.println("Sorting: O(n log n)");
        System.out.println("First Occurrence: O(log n)");
        System.out.println("Last Occurrence: O(log n)");
        System.out.println("Lower Bound: O(log n)");
        System.out.println("Upper Bound: O(log n)");
        System.out.println("Rotated Search: O(log n)");
        System.out.println("2D Search: O(rows + columns)");
        System.out.println("Binary Search on Answer: O(n log S)");
        System.out.println("Binary Search requires sorted data.");
    }

    // MAIN METHOD
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] runs = {1, 4, 6, 2, 0, 3};
        int[] scores = {10, 20, 30, 40, 50, 60};
        String[] players = {"A", "B", "C"};

        int[] duplicateScores = {10, 20, 20, 20, 30, 40};

        int choice;

        do {
            System.out.println("\n===== SCORELENS CRICKET ANALYZER =====");

            System.out.println("\n--- MODULE 1 ---");
            System.out.println("1. Score Calculation");
            System.out.println("2. Binary Search");
            System.out.println("3. Display Ball Scores");
            System.out.println("4. Sort Player Scores");
            System.out.println("5. Compare Every Score");
            System.out.println("6. Generate Subsets");
            System.out.println("7. Total Runs");
            System.out.println("8. Linear Search");
            System.out.println("9. Brute Force Range Sum");
            System.out.println("10. Prefix Sum");
            System.out.println("11. Recursive Sum");
            System.out.println("12. Feasibility Check");

            System.out.println("\n--- MODULE 2 ---");
            System.out.println("13. Factorial Using Recursion");
            System.out.println("14. Fibonacci Series");
            System.out.println("15. Power Calculation");
            System.out.println("16. Print Numbers");
            System.out.println("17. Reverse Array");
            System.out.println("18. Palindrome Check");
            System.out.println("19. Generate Permutations");
            System.out.println("20. Recursive Number Sum");
            System.out.println("21. Iteration vs Recursion");

            System.out.println("\n--- MODULE 3 ---");
            System.out.println("22. ArrayList Operations");
            System.out.println("23. String Methods");
            System.out.println("24. Prefix Sum Array");

            System.out.println("\n--- MODULE 4 ---");
            System.out.println("25. Linear Search");
            System.out.println("26. Binary Search");
            System.out.println("27. First Occurrence");
            System.out.println("28. Last Occurrence");
            System.out.println("29. Lower Bound");
            System.out.println("30. Upper Bound");
            System.out.println("31. Search Rotated Array");
            System.out.println("32. Binary Search on Answer");
            System.out.println("33. Monotonic Feasibility");
            System.out.println("34. Search in 2D Array");
            System.out.println("35. Compare Search Strategies");
            System.out.println("36. Searching Complexity");

            System.out.println("\n0. Exit");

            System.out.print("\nEnter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    scoreCalculation(100, 5);
                    break;

                case 2:
                    System.out.print("Enter Score: ");
                    binarySearch(scores, sc.nextInt());
                    break;

                case 3:
                    displayBallScores(runs);
                    break;

                case 4:
                    sortScores(scores.clone());
                    break;

                case 5:
                    compareScores(scores);
                    break;

                case 6:
                    generateSubsets(players, 0, "");
                    break;

                case 7:
                    totalRuns(runs);
                    break;

                case 8:
                    System.out.print("Enter Score: ");
                    linearSearch(scores, sc.nextInt());
                    break;

                case 9:
                    bruteForceSum(runs, 1, 3);
                    break;

                case 10:
                    prefixSum(runs, 1, 3);
                    break;

                case 11:
                    System.out.println("Recursive Total: "
                            + recursiveSum(runs, runs.length));
                    break;

                case 12:
                    feasibilityCheck(runs.length);
                    break;

                case 13:
                    System.out.print("Enter Number: ");
                    System.out.println("Factorial: "
                            + factorial(sc.nextInt()));
                    break;

                case 14:
                    System.out.print("Enter Terms: ");
                    int terms = sc.nextInt();

                    for (int i = 0; i < terms; i++) {
                        System.out.print(fibonacci(i) + " ");
                    }
                    System.out.println();
                    break;

                case 15:
                    System.out.print("Enter Base: ");
                    int base = sc.nextInt();

                    System.out.print("Enter Power: ");
                    int p = sc.nextInt();

                    if (p < 0) {
                        System.out.println("Enter non-negative power");
                    } else {
                        System.out.println("Result: " + power(base, p));
                    }
                    break;

                case 16:
                    System.out.print("Enter Number: ");
                    printNumbers(sc.nextInt());
                    System.out.println();
                    break;

                case 17:
                    int[] arr = {1, 2, 3, 4, 5};

                    reverseArray(arr, 0, arr.length - 1);

                    System.out.println("Reversed Array: "
                            + Arrays.toString(arr));
                    break;

                case 18:
                    System.out.print("Enter Word: ");
                    String word = sc.next();

                    if (palindrome(word, 0, word.length() - 1)) {
                        System.out.println("Palindrome");
                    } else {
                        System.out.println("Not Palindrome");
                    }
                    break;

                case 19:
                    System.out.print("Enter String: ");
                    String str = sc.next();

                    permutations(str, "");
                    break;

                case 20:
                    System.out.print("Enter Number: ");
                    System.out.println("Sum: "
                            + numberSum(sc.nextInt()));
                    break;

                case 21:
                    System.out.print("Enter Number: ");
                    int n = sc.nextInt();

                    System.out.println("Iteration Sum: "
                            + iterativeSum(n));

                    System.out.println("Recursion Sum: "
                            + numberSum(n));
                    break;

                case 22:
                    arrayListOperations();
                    break;

                case 23:
                    System.out.print("Enter Player Name: ");
                    String name = sc.next();

                    if (name.length() > 0) {
                        stringMethods(name);
                    }
                    break;

                case 24:
                    prefixSumArray(runs, sc);
                    break;

                case 25:
                    System.out.print("Enter Score: ");
                    linearSearchModule4(scores, sc.nextInt());
                    break;

                case 26:
                    System.out.print("Enter Score: ");
                    int searchScore = sc.nextInt();

                    int binaryResult =
                            binarySearchModule4(scores, searchScore);

                    System.out.println("Index: " + binaryResult);
                    break;

                case 27:
                    System.out.print("Enter Score: ");
                    System.out.println("First Occurrence: "
                            + firstOccurrence(
                                    duplicateScores, sc.nextInt()));
                    break;

                case 28:
                    System.out.print("Enter Score: ");
                    System.out.println("Last Occurrence: "
                            + lastOccurrence(
                                    duplicateScores, sc.nextInt()));
                    break;

                case 29:
                    System.out.print("Enter Score: ");
                    System.out.println("Lower Bound: "
                            + lowerBound(scores, sc.nextInt()));
                    break;

                case 30:
                    System.out.print("Enter Score: ");
                    System.out.println("Upper Bound: "
                            + upperBound(scores, sc.nextInt()));
                    break;

                case 31:
                    int[] rotated = {40, 50, 60, 10, 20, 30};

                    System.out.print("Enter Score: ");
                    int rotatedTarget = sc.nextInt();

                    System.out.println("Index: "
                            + rotatedSearch(rotated, rotatedTarget));
                    break;

                case 32:
                    int[] packages = {3, 2, 2, 4, 1, 4};

                    System.out.print("Enter Maximum Days: ");
                    int days = sc.nextInt();

                    System.out.println("Minimum Capacity: "
                            + minimumCapacity(packages, days));
                    break;

                case 33:
                    int[] delivery = {3, 2, 2, 4, 1, 4};

                    System.out.print("Enter Maximum Days: ");
                    int d = sc.nextInt();

                    monotonicCheck(delivery, d);
                    break;

                case 34:
                    int[][] matrix = {
                        {1, 4, 7, 11},
                        {2, 5, 8, 12},
                        {3, 6, 9, 16},
                        {10, 13, 14, 17}
                    };

                    System.out.print("Enter Number: ");
                    int target = sc.nextInt();

                    if (search2D(matrix, target)) {
                        System.out.println("Element Found");
                    } else {
                        System.out.println("Element Not Found");
                    }
                    break;

                case 35:
                    System.out.print("Enter Score: ");
                    compareSearch(scores, sc.nextInt());
                    break;

                case 36:
                    searchingComplexity();
                    break;

                case 0:
                    System.out.println(
                            "Thank You for Using ScoreLens!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}
