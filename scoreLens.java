
import java.util.*;

public class scoreLens {

    // 1. Score Calculation - O(1)
    static void scoreCalculation(int runs, int extras) {
        System.out.println("Total Score: " + (runs + extras));
    }

    // 2. Binary Search - O(log n)
    static void binarySearch(int[] scores, int target) {
        int low = 0, high = scores.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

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
        System.out.println("Sorted Scores: " + Arrays.toString(scores));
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

    // 13. Factorial Using Recursion - O(n)
    static int factorial(int n) {
        if (n <= 1) {
            return 1;
        }

        return n * factorial(n - 1);
    }

    // 14. Fibonacci Using Recursion - O(2^n)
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

    // 21. Iteration vs Recursion - O(n)
    static int iterativeSum(int n) {
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        return sum;
    }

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

        System.out.println("Contains 'Vir': "
                + name.contains("Vir"));

        System.out.println("Replace: "
                + name.replace("Virat", "Player"));

        System.out.println("Equals Virat: "
                + name.equals("Virat"));
    }

    // 24. Prefix Sum Array
    static void prefixSumArray(int[] runs) {
        int[] prefix = new int[runs.length + 1];

        for (int i = 0; i < runs.length; i++) {
            prefix[i + 1] = prefix[i] + runs[i];
        }

        System.out.println("Prefix Sum: "
                + Arrays.toString(
                    Arrays.copyOfRange(prefix, 1, prefix.length)
                ));

        Scanner sc = new Scanner(System.in);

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

    // Main Method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] runs = {1, 4, 6, 2, 0, 3};
        int[] scores = {10, 20, 30, 40, 50, 60};
        String[] players = {"A", "B", "C"};

        int choice;

        do {
            System.out.println("\n===== SCORELENS CRICKET ANALYZER =====");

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
            System.out.println("11. Recursive Sum of Runs");
            System.out.println("12. Feasibility Check");
            System.out.println("13. Factorial Using Recursion");
            System.out.println("14. Fibonacci Series");
            System.out.println("15. Power Calculation");
            System.out.println("16. Print Numbers");
            System.out.println("17. Reverse Array Using Recursion");
            System.out.println("18. Palindrome Check");
            System.out.println("19. Generate Permutations");
            System.out.println("20. Recursive Number Sum");
            System.out.println("21. Iteration vs Recursion");
            System.out.println("22. ArrayList Operations");
            System.out.println("23. String Methods");
            System.out.println("24. Prefix Sum Array");
            System.out.println("0. Exit");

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
                        System.out.println(
                                "Enter non-negative power");
                    } else {
                        System.out.println(
                                "Result: " + power(base, p));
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
                    System.out.println(
                            "Sum: " + numberSum(sc.nextInt()));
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
                    stringMethods(name);
                    break;

                case 24:
                    prefixSumArray(runs);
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
