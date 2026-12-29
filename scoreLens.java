
import java.util.Arrays;
import java.util.Scanner;

public class scoreLens {

    // 1. Score Calculation - O(1)
    static void scoreCalculation(int runs, int extras) {
        System.out.println("Total Score: " + (runs + extras));
    }

    // 2. Binary Search - O(log n)
    static void binarySearch(int[] scores, int target) {
        int low = 0;
        int high = scores.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (scores[mid] == target) {
                System.out.println("Score Found at index: " + mid);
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

        int total = prefix[right + 1] - prefix[left];

        System.out.println("Prefix Range Runs: " + total);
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

    // Main Method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] runs = {1, 4, 6, 2, 0, 3};
        int[] scores = {10, 20, 30, 40, 50, 60};
        String[] players = {"A", "B", "C"};

        int choice = -1;

        do {
            System.out.println("\n==================================");
            System.out.println("    SCORELENS CRICKET ANALYZER");
            System.out.println("==================================");

            System.out.println("1. Score Calculation");
            System.out.println("2. Binary Search");
            System.out.println("3. Display Ball Scores");
            System.out.println("4. Sort Player Scores");
            System.out.println("5. Compare Every Score");
            System.out.println("6. Generate Player Subsets");
            System.out.println("7. Calculate Total Runs");
            System.out.println("8. Linear Search");
            System.out.println("9. Brute Force Range Sum");
            System.out.println("10. Prefix Sum");
            System.out.println("11. Recursive Sum");
            System.out.println("12. Feasibility Check");
            System.out.println("0. Exit");

            System.out.print("\nEnter Your Choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                sc.next();
                continue;
            }

            choice = sc.nextInt();

            switch (choice) {

                case 1: {
                    scoreCalculation(100, 5);
                    break;
                }

                case 2: {
                    System.out.print("Enter Score to Search: ");
                    int target = sc.nextInt();
                    binarySearch(scores, target);
                    break;
                }

                case 3: {
                    displayBallScores(runs);
                    break;
                }

                case 4: {
                    sortScores(scores.clone());
                    break;
                }

                case 5: {
                    compareScores(scores);
                    break;
                }

                case 6: {
                    System.out.println("Player Subsets:");
                    generateSubsets(players, 0, "");
                    break;
                }

                case 7: {
                    totalRuns(runs);
                    break;
                }

                case 8: {
                    System.out.print("Enter Score to Search: ");
                    int search = sc.nextInt();
                    linearSearch(scores, search);
                    break;
                }

                case 9: {
                    bruteForceSum(runs, 1, 3);
                    break;
                }

                case 10: {
                    prefixSum(runs, 1, 3);
                    break;
                }

                case 11: {
                    System.out.println("Recursive Total: "
                            + recursiveSum(runs, runs.length));
                    break;
                }

                case 12: {
                    feasibilityCheck(runs.length);
                    break;
                }

                case 0: {
                    System.out.println("Thank You for Using ScoreLens!");
                    break;
                }

                default: {
                    System.out.println("Invalid Choice!");
                }
            }

        } while (choice != 0);

        sc.close();
    }
}
