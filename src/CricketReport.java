public class CricketReport {
    public static void main(String[] args) {
        String[] batsmen = {"Jacques Kallis", "Hashim Amla", "AB De Villiers"};
        String[] stadiums = {"Kingsmead", "St Georges", "Wanderers"};

        //  scored by
        int[][] runs = {
                {5000, 3800, 4200},  // Kingsmead
                {3500, 3700, 3900},  // St Georges
                {6200, 5000, 5200}   // Wanderers
        };

        // the display table
        System.out.printf("%-12s %-15s %-15s %-15s\n", "Stadium", batsmen[0], batsmen[1], batsmen[2]);
        for (int i = 0; i < stadiums.length; i++) {
            System.out.printf("%-12s", stadiums[i]);
            for (int j = 0; j < batsmen.length; j++) {
                System.out.printf("%-15d", runs[i][j]);
            }
            System.out.println();
        }

        // Calculating the totals per batsman
        int[] totalRuns = new int[batsmen.length];
        for (int j = 0; j < batsmen.length; j++) {
            for (int i = 0; i < stadiums.length; i++) {
                totalRuns[j] += runs[i][j];
            }
        }

        System.out.println("\nTotal Runs per Batsman:");
        for (int j = 0; j < batsmen.length; j++) {
            System.out.println(batsmen[j] + ": " + totalRuns[j]);
        }

        // Find most runs scored per stadium
        System.out.println("\nHighest Runs Per Stadium:");
        for (int i = 0; i < stadiums.length; i++) {
            int max = runs[i][0];
            int index = 0;
            for (int j = 1; j < batsmen.length; j++) {
                if (runs[i][j] > max) {
                    max = runs[i][j];
                    index = j;
                }
            }
            System.out.println(stadiums[i] + ": " + batsmen[index] + " scored " + max);
        }

        // the stadium with most total runs
        int[] stadiumTotals = new int[stadiums.length];
        for (int i = 0; i < stadiums.length; i++) {
            for (int j = 0; j < batsmen.length; j++) {
                stadiumTotals[i] += runs[i][j];
            }
        }

        int maxTotal = stadiumTotals[0];
        int stadiumIndex = 0;
        for (int i = 1; i < stadiums.length; i++) {
            if (stadiumTotals[i] > maxTotal) {
                maxTotal = stadiumTotals[i];
                stadiumIndex = i;
            }
        }

        System.out.println("\nStadium with the Most Runs: " + stadiums[stadiumIndex] + " (" + maxTotal + ")");
    }
}
