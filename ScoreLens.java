import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ScoreLens {

    static class Delivery {
        int ballNumber;
        String batter;
        String bowler;
        int batterRuns;
        String extraType;
        int extras;
        int totalRuns;
        boolean wicket;
        boolean legalBall;

        Delivery(int ballNumber, String batter, String bowler,
                 int batterRuns, String extraType, int extras,
                 int totalRuns, boolean wicket, boolean legalBall) {
            this.ballNumber = ballNumber;
            this.batter = batter;
            this.bowler = bowler;
            this.batterRuns = batterRuns;
            this.extraType = extraType;
            this.extras = extras;
            this.totalRuns = totalRuns;
            this.wicket = wicket;
            this.legalBall = legalBall;
        }
    }

    static class PlayerStats {
        int runs = 0;
        int ballsFaced = 0;
    }

    static class BowlerStats {
        int runsConceded = 0;
        int wickets = 0;
    }

    static class Match {
        int totalRuns = 0;
        int wickets = 0;
        int legalBalls = 0;
        int currentOverRuns = 0;

        ArrayList<Delivery> deliveries = new ArrayList<>();
        HashMap<String, PlayerStats> players = new HashMap<>();
        HashMap<String, BowlerStats> bowlers = new HashMap<>();
        ArrayList<Integer> overRuns = new ArrayList<>();
    }

    static int readInt(Scanner sc, String message, int min, int max) {
        while (true) {
            System.out.print(message);
            if (sc.hasNextInt()) {
                int value = sc.nextInt();
                if (value >= min && value <= max) {
                    return value;
                }
            } else {
                sc.next();
            }
            System.out.println("Enter a valid number between " + min + " and " + max + ".");
        }
    }

    static String readExtraType(Scanner sc) {
        while (true) {
            System.out.print("Extra type (none/wide/noball/bye/legbye): ");
            String type = sc.next().toLowerCase();

            if (type.equals("none") || type.equals("wide")
                    || type.equals("noball") || type.equals("bye")
                    || type.equals("legbye")) {
                return type;
            }
            System.out.println("Invalid extra type. Try again.");
        }
    }

    // O(1) score update for one delivery.
    static void addDelivery(Match match, String batter, String bowler,
                            int batterRuns, String extraType,
                            int additionalExtras, boolean wicket) {

        int automaticExtra = 0;
        if (extraType.equals("wide") || extraType.equals("noball")) {
            automaticExtra = 1;
        }

        int extras = automaticExtra + additionalExtras;
        int deliveryTotal = batterRuns + extras;
        boolean legalBall = !extraType.equals("wide") && !extraType.equals("noball");

        match.totalRuns += deliveryTotal;
        if (wicket) {
            match.wickets++;
        }

        match.currentOverRuns += deliveryTotal;

        if (legalBall) {
            match.legalBalls++;

            // Six legal deliveries complete one over.
            if (match.legalBalls % 6 == 0) {
                match.overRuns.add(match.currentOverRuns);
                match.currentOverRuns = 0;
            }
        }

        Delivery delivery = new Delivery(
                match.deliveries.size() + 1, batter, bowler,
                batterRuns, extraType, extras, deliveryTotal, wicket, legalBall
        );
        match.deliveries.add(delivery);

        // HashMap provides quick player-wise statistics.
        PlayerStats batterStats = match.players.get(batter);
        if (batterStats == null) {
            batterStats = new PlayerStats();
            match.players.put(batter, batterStats);
        }
        batterStats.runs += batterRuns;
        if (!extraType.equals("wide")) {
            batterStats.ballsFaced++;
        }

        BowlerStats bowlerStats = match.bowlers.get(bowler);
        if (bowlerStats == null) {
            bowlerStats = new BowlerStats();
            match.bowlers.put(bowler, bowlerStats);
        }

        // Byes and leg-byes are not charged to the bowler.
        int bowlerRuns = batterRuns;
        if (extraType.equals("wide") || extraType.equals("noball")) {
            bowlerRuns += extras;
        }
        bowlerStats.runsConceded += bowlerRuns;

        if (wicket) {
            bowlerStats.wickets++;
        }
    }

    static String oversText(int legalBalls) {
        return (legalBalls / 6) + "." + (legalBalls % 6);
    }

    static void showScoreboard(Match match) {
        double runRate = 0.0;
        if (match.legalBalls > 0) {
            runRate = match.totalRuns / (match.legalBalls / 6.0);
        }

        System.out.println("\n========== SCORELENS SCOREBOARD ==========");
        System.out.println("Score: " + match.totalRuns + "/" + match.wickets);
        System.out.println("Overs: " + oversText(match.legalBalls));
        System.out.printf("Run rate: %.2f%n", runRate);
        System.out.println("==========================================");
    }

    static void showTimeline(Match match) {
        System.out.println("\n-------------- BALL-BY-BALL TIMELINE --------------");

        if (match.deliveries.isEmpty()) {
            System.out.println("No deliveries recorded.");
        }

        for (Delivery ball : match.deliveries) {
            System.out.print("Ball " + ball.ballNumber + ": "
                    + ball.batter + " vs " + ball.bowler
                    + " -> " + ball.totalRuns + " run(s)");

            if (ball.wicket) {
                System.out.print(" | WICKET");
            }
            if (!ball.extraType.equals("none")) {
                System.out.print(" | " + ball.extraType.toUpperCase());
            }
            System.out.println();
        }
        System.out.println("---------------------------------------------------");
    }

    static void showPlayerStats(Match match) {
        System.out.println("\n--------------- BATTER STATISTICS ----------------");
        for (Map.Entry<String, PlayerStats> entry : match.players.entrySet()) {
            PlayerStats stats = entry.getValue();
            System.out.println(entry.getKey() + ": " + stats.runs
                    + " runs, " + stats.ballsFaced + " balls");
        }

        System.out.println("\n--------------- BOWLER STATISTICS ----------------");
        for (Map.Entry<String, BowlerStats> entry : match.bowlers.entrySet()) {
            BowlerStats stats = entry.getValue();
            System.out.println(entry.getKey() + ": " + stats.runsConceded
                    + " runs conceded, " + stats.wickets + " wicket(s)");
        }
        System.out.println("--------------------------------------------------");
    }

    // Recursion: sum delivery runs.
    static int recursiveSum(ArrayList<Delivery> deliveries, int n) {
        if (n == 0) {
            return 0;
        }
        return deliveries.get(n - 1).totalRuns
                + recursiveSum(deliveries, n - 1);
    }

    // Prefix sum: cumulative score after each over.
    static int[] buildPrefixSums(ArrayList<Integer> overRuns) {
        int[] prefix = new int[overRuns.size() + 1];

        for (int i = 0; i < overRuns.size(); i++) {
            prefix[i + 1] = prefix[i] + overRuns.get(i);
        }
        return prefix;
    }

    static int rangeScore(int[] prefix, int left, int right) {
        // left and right are zero-based over indexes, inclusive.
        return prefix[right + 1] - prefix[left];
    }

    static void showOverAnalysis(Match match, Scanner sc) {
        ArrayList<Integer> allOvers = new ArrayList<>(match.overRuns);

        // Include the current incomplete over, if it has runs.
        if (match.currentOverRuns > 0) {
            allOvers.add(match.currentOverRuns);
        }

        System.out.println("\n---------------- OVER ANALYSIS ----------------");
        if (allOvers.isEmpty()) {
            System.out.println("No over data available.");
            return;
        }

        for (int i = 0; i < allOvers.size(); i++) {
            System.out.println("Over " + (i + 1) + ": "
                    + allOvers.get(i) + " run(s)");
        }

        int[] prefix = buildPrefixSums(allOvers);
        System.out.println("Cumulative scores:");
        for (int i = 1; i < prefix.length; i++) {
            System.out.println("After over " + i + ": " + prefix[i]);
        }

        System.out.println("Enter an over range to calculate its total.");
        int left = readInt(sc, "Starting over: ", 1, allOvers.size());
        int right = readInt(sc, "Ending over: ", left, allOvers.size());
        System.out.println("Runs in overs " + left + "-" + right + ": "
                + rangeScore(prefix, left - 1, right - 1));

        // Sliding window: runs in the latest two overs.
        int windowSize = Math.min(2, allOvers.size());
        int recentRuns = 0;
        for (int i = allOvers.size() - windowSize; i < allOvers.size(); i++) {
            recentRuns += allOvers.get(i);
        }
        System.out.println("Runs in the latest " + windowSize
                + " over(s): " + recentRuns);
        System.out.println("------------------------------------------------");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Match match = new Match();

        System.out.println("==============================================");
        System.out.println("       ScoreLens - Cricket Ball Analyzer");
        System.out.println("==============================================");

        int numberOfDeliveries = readInt(
                sc, "How many deliveries do you want to enter? ", 1, 10000
        );

        for (int i = 0; i < numberOfDeliveries; i++) {
            System.out.println("\nEnter details for delivery " + (i + 1));

            System.out.print("Batter name: ");
            String batter = sc.next();

            System.out.print("Bowler name: ");
            String bowler = sc.next();

            int batterRuns = readInt(sc, "Runs scored by batter (0-6): ", 0, 6);
            String extraType = readExtraType(sc);

            int additionalExtras = 0;
            if (!extraType.equals("none")) {
                additionalExtras = readInt(
                        sc, "Additional extra runs (0 if none): ", 0, 20
                );
            }

            System.out.print("Was there a wicket? (y/n): ");
            boolean wicket = sc.next().equalsIgnoreCase("y");

            addDelivery(match, batter, bowler, batterRuns,
                    extraType, additionalExtras, wicket);

            showScoreboard(match);
        }

        System.out.println("\n=============== FINAL MATCH REPORT ===============");
        showScoreboard(match);
        showTimeline(match);
        showPlayerStats(match);
        showOverAnalysis(match, sc);

        System.out.println("\nRecursion example - sum of delivery runs: "
                + recursiveSum(match.deliveries, match.deliveries.size()));

        System.out.println("\nThank you for using ScoreLens!");
        sc.close();
    }
}
